package com.hxsay.device.inspection.service;

import api.system.SystemServiceApi;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.hxsay.device.inspection.dao.InspectionRecord;
import com.hxsay.device.inspection.mapper.InspectionRecordMapper;
import com.hxsay.device.inspection.service.IInspectionRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.device.service.IDevicesService;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

    void checkDeviceInspectionRegionDuplicate(Long deviceId, Long regionId){
        if (deviceId == null || regionId == null){
            throw  ServiceExceptionUtil.exception(ErrorCodeConstants.DEVICES_ID_ILLEGAL);
        }
        if (getOne(new QueryWrapper<InspectionRecord>().eq("device_id", deviceId).eq("region_id", regionId)) != null){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DEVICES_INSPECTION_REGION_DUPLICATE);
        }
    }
}
