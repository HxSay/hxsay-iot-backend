package com.hxsay.device.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.device.dao.pojo.DeviceSparePartRelation;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author hxsay
 * @since 2025-04-11
 */
public interface IDeviceSparePartRelationService extends IService<DeviceSparePartRelation> {
    public void addDeviceSparePartRelation(DeviceSparePartRelation deviceSparePartRelation);
    public void updateDeviceSparePartRelation(DeviceSparePartRelation deviceSparePartRelation);
    public void deleteDeviceSparePartRelation(DeviceSparePartRelation deviceSparePartRelation);
}
