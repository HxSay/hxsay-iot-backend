package com.hxsay.device.inspection.service;

import api.system.SystemServiceApi;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.hxsay.device.inspection.constants.InspectionType;
import com.hxsay.device.inspection.constants.InspectionWorkOrderStatus;
import com.hxsay.device.inspection.dao.InspectionRecord;
import com.hxsay.device.inspection.dao.dto.InsRecordDto;
import com.hxsay.device.inspection.mapper.InspectionRecordMapper;
import com.hxsay.device.inspection.service.IInspectionRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.device.service.IDevicesService;
import com.hxsay.device.service.IShortMessageService;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.model.Filters;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
import hxsay.iot.common.mongodb.MongoConstants;
import hxsay.iot.common.mongodb.service.HxMongoUtils;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author hxsay
 * @since 2025-04-22
 */
@Service
public class InspectionRecordServiceImpl extends ServiceImpl<InspectionRecordMapper, InspectionRecord> implements IInspectionRecordService {

    @Autowired
    IInspectionRecordDetailsService detailsService;
    @Autowired
    IDevicesService devicesService;
    @Autowired
    SystemServiceApi systemServiceApi;
    @Autowired
    HxMongoUtils hxMongoUtils;
    @Autowired
    IShortMessageService shortMessageService;
    @Override
    public void addDeviceInspectionRecord(InspectionRecord record) {
        //1. 检查巡检详情id是否合法
        detailsService.isDetailIdExist(record.getCheckItems());
        //2. 检查设备id是否存在
        devicesService.checkDeviceExist(record.getDeviceId());
        //3. 用户、审评人是否合法
        systemServiceApi.checkUserExist(record.getInspectorId());
        systemServiceApi.checkUserExist(record.getApproverId());
        //4. 校验巡检区域和设备是否重复，一个巡检区域的一个设备只能有一个巡检工单配置
        checkDeviceInspectionRegionDuplicate(record.getDeviceId(), record.getRegionId());
        //5.将单个设备的巡检工单插入数据库
        save(record);
    }


    @Override
    public void addDailyInspectionRecord(InsRecordDto dto) {
        //1. 校验参数合法性，这里就不校验了，太麻烦
        //todo ts 有时间完成校验功能

        //设置巡检工单类型为日常巡检
        dto.setInspectType(InspectionType.DAILY_INSPECTION.getCode());

        //设置巡检工单状态状态为初始化
        dto.setStatus(InspectionWorkOrderStatus.INITIALIZED.getCode());

        //2. InsRecordDto转Bson.Document
        Document document = Document.parse(JSONObject.toJSONString(dto));
        //3. 将巡检工单存入到mongdb
        hxMongoUtils.insertOne(MongoConstants.INSPECTION_DATABASE,
                MongoConstants.DAILY_INSPECTION_RECORD_COLLECTION,
                document);
    }

    @Override
    public List<InsRecordDto> listRecordByUserId(Long userId, Integer inspectionType, Integer pageNum, Integer pageSize) {
        MongoCollection<Document> collection = getInspectionCollectionByType(inspectionType);
        if(collection != null){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.INSPECTION_RECORD_MONGODB_TABLE_NOT_EXISTS);
        }
        //构建查询过滤器
        Bson filter = Filters.and(
                Filters.eq("inspector_id", userId),
                Filters.eq("status", InspectionWorkOrderStatus.INITIALIZED.getCode())
        );
        //计算分页查询的相关参数
        int skip = (pageNum - 1) * pageSize;
        //执行分页查询
        MongoCursor<Document> cursor = collection.find(filter).skip(skip).limit(pageSize).iterator();
        List<InsRecordDto> result = new ArrayList<>();
        while (cursor.hasNext()){
            Document document = cursor.next();
            InsRecordDto dto = JSONObject.parseObject(document.toJson(), InsRecordDto.class);
            result.add(dto);
        }
        return result;
    }

    @Override
    public void fillInspectionRecord(InsRecordDto dto) {
        dto.setStatus(InspectionWorkOrderStatus.SUBMITTED.getCode());
        Document document = Document.parse(JSONObject.toJSONString(dto));
        hxMongoUtils.insertOne(MongoConstants.INSPECTION_DATABASE,
                MongoConstants.DAILY_INSPECTION_RECORD_COLLECTION,
                document
        );

        Long approverId = dto.getApproverId();
        shortMessageService.sendMessage(approverId,"您有一个巡检任务需要审核!");
    }

    @Override
    public void auditRecord(InsRecordDto dto) {
        dto.setStatus(InspectionWorkOrderStatus.APPROVED.getCode());
        Document document = Document.parse(JSONObject.toJSONString(dto));
        Document filter =new Document(
                "id",
                dto.getId()
        );
        hxMongoUtils.updateOne(MongoConstants.INSPECTION_DATABASE,
                MongoConstants.DAILY_INSPECTION_RECORD_COLLECTION,
                filter,
                document
        );
    }

    MongoCollection<Document> getInspectionCollectionByType(Integer inspectionType){
        MongoCollection<Document> collection = null;
        if(inspectionType == InspectionType.DAILY_INSPECTION.getCode()){
            collection = hxMongoUtils.getCollection(MongoConstants.INSPECTION_DATABASE, MongoConstants.DAILY_INSPECTION_RECORD_COLLECTION);
        }else if(inspectionType == InspectionType.WEEKLY_INSPECTION.getCode()){
            collection = hxMongoUtils.getCollection(MongoConstants.INSPECTION_DATABASE, MongoConstants.WEEKLY_INSPECTION_RECORD_COLLECTION);
        }else if(inspectionType == InspectionType.MONTHLY_INSPECTION.getCode()){
            collection = hxMongoUtils.getCollection(MongoConstants.INSPECTION_DATABASE, MongoConstants.MONTHLY_INSPECTION_RECORD_COLLECTION);
        }else if(inspectionType == InspectionType.SEMIANNUAL_INSPECTION.getCode()){
            collection = hxMongoUtils.getCollection(MongoConstants.INSPECTION_DATABASE, MongoConstants.QUARTERLY_INSPECTION_RECORD_COLLECTION);
        }else if(inspectionType == InspectionType.ANNUAL_INSPECTION.getCode()){
            collection = hxMongoUtils.getCollection(MongoConstants.INSPECTION_DATABASE, MongoConstants.YEARLY_INSPECTION_RECORD_COLLECTION);
        }
        return collection;
    }


    void checkDeviceInspectionRegionDuplicate(Long deviceId, Long regionId){
        if (deviceId == null || regionId == null){
            throw  ServiceExceptionUtil.exception(ErrorCodeConstants.DEVICES_ID_ILLEGAL);
        }
        if (getOne(new QueryWrapper<InspectionRecord>().eq("device_id", deviceId).eq("region_id", regionId)) != null){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DEVICES_INSPECTION_REGION_DUPLICATE);
        }
    }
}
