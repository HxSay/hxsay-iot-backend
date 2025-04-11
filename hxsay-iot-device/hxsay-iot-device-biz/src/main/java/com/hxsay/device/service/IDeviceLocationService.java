package com.hxsay.device.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.device.dao.pojo.DeviceLocation;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author hxsay
 * @since 2025-04-08
 */
@Mapper
public interface IDeviceLocationService extends IService<DeviceLocation> {

    public void addDeviceLocation(DeviceLocation deviceLocation);
    public void delDeviceLocationById(Long id);
    public void updateDeviceLocationById(DeviceLocation deviceLocation);

}
