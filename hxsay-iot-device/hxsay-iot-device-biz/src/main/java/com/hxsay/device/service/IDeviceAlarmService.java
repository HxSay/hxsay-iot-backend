package com.hxsay.device.service;
import com.hxsay.device.dao.pojo.DeviceAlarm;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author hxsay
 * @since 2025-04-08
 */
public interface IDeviceAlarmService extends IService<DeviceAlarm> {
    public DeviceAlarm addDeviceAlarm(DeviceAlarm deviceAlarm);
    public void delDeviceAlarmById(Long id);
    public void updateDeviceAlarmById(DeviceAlarm deviceAlarm);
}
