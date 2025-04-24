package com.hxsay.device.inspection.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.device.inspection.dao.InspectionRecordDetail;
import com.hxsay.device.inspection.dao.dto.InspectionRecordDetailsReqDto;
import com.hxsay.device.inspection.mapper.InspectionRecordDetailsMapper;
import com.hxsay.device.service.IDevicesService;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
import hxsay.iot.common.utils.HxStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
public class InspectionRecordDetailsServiceImpl extends ServiceImpl<InspectionRecordDetailsMapper, InspectionRecordDetail> implements IInspectionRecordDetailsService {

    @Autowired
    IDevicesService devicesService;
    @Override
    public void addInspectionDetails(InspectionRecordDetailsReqDto dto) {
        //1. 检查设备id是否存在
        devicesService.checkDeviceExist(dto.getDeviceId());
        //2. 将每个巡检项的设备id设置成deviceid
        Long deviceId = dto.getDeviceId();
        List<InspectionRecordDetail> detailList = dto.getDetailsList();
        if(detailList == null || detailList.isEmpty()){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.INSPECTION_RECORD_DETAILS_EMPTY);
        }
        detailList.forEach(
                item -> item.setDeviceId(deviceId)
        );
        //3. 将巡检项目写入数据库
        saveBatch(detailList);
    }

    @Override
    public List<InspectionRecordDetail> getInspectionRecordDetailByDeviceId(Long companyId, Long deviceId) {
        LambdaQueryWrapper<InspectionRecordDetail> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(InspectionRecordDetail::getDeviceId,deviceId);
        queryWrapper.eq(InspectionRecordDetail::getCompanyId,companyId);
        queryWrapper.orderByAsc(InspectionRecordDetail::getId);
        List<InspectionRecordDetail> list = list(queryWrapper);
        return list;
    }

    @Override
    public void isDetailIdExist(String checkItemIds) {
        // checkItemIds得格式形如1,2,3,...，按照逗号将其id分开
        List<Long> idList = HxStringUtils.stringToLongList(checkItemIds);
        if(idList == null || idList.isEmpty()){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.INSPECTION_RECORD_DETAILS_EMPTY);
        }
        LambdaQueryWrapper<InspectionRecordDetail> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(InspectionRecordDetail::getId,idList);
        if(list(queryWrapper) == null || list(queryWrapper).isEmpty()){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.INSPECTION_RECORD_DETAILS_NOT_EXIST);
        }
    }
}
