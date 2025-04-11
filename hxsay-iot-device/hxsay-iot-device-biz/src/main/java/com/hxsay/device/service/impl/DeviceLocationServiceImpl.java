package com.hxsay.device.service.impl;

import com.hxsay.device.dao.pojo.DeviceLocation;
import com.hxsay.device.mapper.DeviceLocationMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.device.service.IDeviceLocationService;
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
public class DeviceLocationServiceImpl extends ServiceImpl<DeviceLocationMapper, DeviceLocation> implements IDeviceLocationService {

    @Autowired
    private DeviceLocationMapper deviceLocationMapper;
    @Autowired
    private IDevicesService devicesService;

    @Override
    public void addDeviceLocation(DeviceLocation deviceLocation) {
        devicesService.checkDeviceExist(deviceLocation.getDeviceId());
        //todo ts检查矿区是否存在
        deviceLocationMapper.insert(deviceLocation);
    }


    @Override
    public void delDeviceLocationById(Long id) {
        deviceLocationMapper.deleteById(id);
    }

    @Override
    public void updateDeviceLocationById(DeviceLocation deviceLocation) {
        deviceLocationMapper.updateById(deviceLocation);
    }
}
