package com.hxsay.device.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hxsay.device.dao.Device;
import com.hxsay.device.mapper.DevicesMapper;
import com.hxsay.device.service.IDevicesService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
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
public class DevicesServiceImpl extends ServiceImpl<DevicesMapper, Device> implements IDevicesService {

    @Autowired
    private DevicesMapper devicesMapper;

    @Override
    public void addDevice(Device device) {
        checkDeviceExist(device);
        devicesMapper.insert(device);
    }

    void checkDeviceExist(Device device){
        String deviceName = device.getDeviceName();
        String deviceNo = device.getDeviceNo();
        LambdaQueryWrapper<Device> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Device::getDeviceName,deviceName).or().eq(Device::getDeviceNo,deviceNo);
        Long count = devicesMapper.selectCount(queryWrapper);
        if(count > 0){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DEVICES_EXISTS);
        }
    }

    @Override
    public void checkDeviceExist(Long deviceId){
        LambdaQueryWrapper<Device> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Device::getId,deviceId);
        Long count = devicesMapper.selectCount(queryWrapper);
        if(count > 0){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DEVICES_EXISTS);
        }
    }

    @Override
    public void updateDevice(Device device) {
        devicesMapper.updateById(device);
    }

    @Override
    public void deleteDevice(Device device) {
        devicesMapper.deleteById(device);
    }

    @Override
    public IPage<Device>  listDevices(IPage<Device> page) {
        IPage<Device> deviceIPage = devicesMapper.selectPage(page, null);
        return deviceIPage;
    }
}
