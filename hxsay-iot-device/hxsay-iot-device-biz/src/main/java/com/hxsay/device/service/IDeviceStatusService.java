package com.hxsay.device.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.device.dao.pojo.DeviceStatus;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author hxsay
 * @since 2025-04-08
 */
public interface IDeviceStatusService extends IService<DeviceStatus> {
    public DeviceStatus addDeviceStatus(DeviceStatus deviceStatus);
    public void delDeviceStatusById(Long id);
    public void updateDeviceStatusById(DeviceStatus deviceStatus);
}
