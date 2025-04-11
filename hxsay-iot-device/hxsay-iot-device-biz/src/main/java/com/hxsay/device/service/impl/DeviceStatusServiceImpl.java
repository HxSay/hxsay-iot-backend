package com.hxsay.device.service.impl;


import com.hxsay.device.dao.pojo.DeviceStatus;
import com.hxsay.device.mapper.DeviceStatusMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.device.service.IDeviceStatusService;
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
public class DeviceStatusServiceImpl extends ServiceImpl<DeviceStatusMapper, DeviceStatus> implements IDeviceStatusService {

    @Autowired
    private DeviceStatusMapper deviceStatusMapper;

    @Autowired
    private IDevicesService deviceService;

    @Override
    public DeviceStatus addDeviceStatus(DeviceStatus deviceStatus) {
        deviceService.checkDeviceExist(deviceStatus.getDeviceId());
        deviceStatusMapper.insert(deviceStatus);
        return deviceStatus;
    }

    @Override
    public void delDeviceStatusById(Long id) {
        deviceStatusMapper.deleteById(id);
    }

    @Override
    public void updateDeviceStatusById(DeviceStatus deviceStatus) {
        deviceStatusMapper.updateById(deviceStatus);
    }
}
