package com.hxsay.device.service.impl;

import com.hxsay.device.dao.pojo.DeviceAlarm;
import com.hxsay.device.mapper.DeviceAlarmMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.device.service.IDeviceAlarmService;
import com.hxsay.device.service.IDevicesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author hxsay
 * @since 2025-04-08
 */
@Service
public class DeviceAlarmServiceImpl extends ServiceImpl<DeviceAlarmMapper, DeviceAlarm> implements IDeviceAlarmService {

    @Autowired
    private DeviceAlarmMapper deviceAlarmMapper;
    @Autowired
    private IDevicesService devicesService;

    @Override
    public DeviceAlarm addDeviceAlarm(DeviceAlarm deviceAlarm) {
        devicesService.checkDeviceExist(deviceAlarm.getDeviceId());
        deviceAlarmMapper.insert(deviceAlarm);
        return deviceAlarm;
    }

    @Override
    public void delDeviceAlarmById(Long id) {
        deviceAlarmMapper.deleteById(id);
    }

    @Override
    public void updateDeviceAlarmById(DeviceAlarm deviceAlarm) {
        deviceAlarmMapper.updateById(deviceAlarm);
    }
}
