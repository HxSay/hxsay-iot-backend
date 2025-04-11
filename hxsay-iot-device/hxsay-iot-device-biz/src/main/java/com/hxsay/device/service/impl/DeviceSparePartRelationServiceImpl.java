package com.hxsay.device.service.impl;

import com.hxsay.device.dao.pojo.DeviceSparePartRelation;
import com.hxsay.device.mapper.DeviceSparePartRelationMapper;
import com.hxsay.device.service.IDeviceSparePartRelationService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author hxsay
 * @since 2025-04-11
 */
@Service
public class DeviceSparePartRelationServiceImpl extends ServiceImpl<DeviceSparePartRelationMapper, DeviceSparePartRelation> implements IDeviceSparePartRelationService {

    @Override
    public void addDeviceSparePartRelation(DeviceSparePartRelation deviceSparePartRelation) {
        this.save(deviceSparePartRelation);
    }

    @Override
    public void updateDeviceSparePartRelation(DeviceSparePartRelation deviceSparePartRelation) {
        this.updateById(deviceSparePartRelation);
    }

    @Override
    public void deleteDeviceSparePartRelation(DeviceSparePartRelation deviceSparePartRelation) {
        this.removeById(deviceSparePartRelation.getId());
    }
}
