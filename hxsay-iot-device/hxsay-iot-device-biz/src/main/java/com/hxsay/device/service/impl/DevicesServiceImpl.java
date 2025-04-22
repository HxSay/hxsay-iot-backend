package com.hxsay.device.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hxsay.device.Constants.DeviceNodeEnum;
import com.hxsay.device.dao.pojo.Device;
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
        device.setParentId(-1L);
        device.setLevel(0L);
        devicesMapper.insert(device);
    }

    @Override
    public void addRootDevice(Device device) {
        device.setNodeType(DeviceNodeEnum.ROOT.getCode());
        addDevice(device);
    }

    @Override
    public void addChildDevice(Device device) {
        Long parentDevice = device.getParentId();
        checkParentDeviceExist(parentDevice);
        addDevice(device);
    }

    @Override
    public IPage<Device> listChildDevice(Long deviceId, IPage<Device> page) {
        checkDeviceExist(deviceId);
        LambdaQueryWrapper<Device> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Device::getParentId,deviceId);
        queryWrapper.eq(Device::getNodeType,DeviceNodeEnum.CHILD.getCode());
        queryWrapper.orderByAsc(Device::getId);
        IPage<Device> deviceIPage = devicesMapper.selectPage(page, queryWrapper);
        return deviceIPage;
    }

    @Override
    public IPage<Device> listLeafDevice(Long deviceId, IPage<Device> page) {
        checkDeviceExist(deviceId);
        checkDeviceExist(deviceId);
        LambdaQueryWrapper<Device> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Device::getParentId,deviceId);
        queryWrapper.eq(Device::getNodeType,DeviceNodeEnum.LEAF.getCode());
        queryWrapper.orderByAsc(Device::getId);
        IPage<Device> deviceIPage = devicesMapper.selectPage(page, queryWrapper);
        return deviceIPage;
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
        if(deviceId == null){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DEVICES_ID_ILLEGAL);
        }
        LambdaQueryWrapper<Device> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Device::getId,deviceId);
        Long count = devicesMapper.selectCount(queryWrapper);
        if(count > 0){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DEVICES_EXISTS);
        }
    }

    @Override
    public void checkParentDeviceExist(Long deviceId){
        if(deviceId == null){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DEVICES_ID_ILLEGAL);
        }
        LambdaQueryWrapper<Device> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Device::getId,deviceId);
        Long count = devicesMapper.selectCount(queryWrapper);
        if(count <= 0){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DEVICES_PARENT_NOT_EXISTS);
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
