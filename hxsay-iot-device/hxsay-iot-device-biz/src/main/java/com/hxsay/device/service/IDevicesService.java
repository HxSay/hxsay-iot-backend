package com.hxsay.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.device.dao.Device;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author hxsay
 * @since 2025-04-08
 */
public interface IDevicesService extends IService<Device> {
    public void addDevice(Device device) ;
    public void updateDevice(Device device);
    public void deleteDevice(Device device);
    public IPage<Device>  listDevices(IPage<Device> page);
}
