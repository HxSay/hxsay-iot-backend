package com.hxsay.device.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.device.dao.pojo.SensorData;
import com.hxsay.device.mapper.SensorDataMapper;
import com.hxsay.device.service.IDevicesService;
import com.hxsay.device.service.ISensorDataService;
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
public class SensorDataServiceImpl extends ServiceImpl<SensorDataMapper, SensorData> implements ISensorDataService {

    @Autowired
    private SensorDataMapper sensorDataMapper;
    @Autowired
    private IDevicesService devicesService;

    @Override
    public SensorData addSensorData(SensorData sensorData) {
        devicesService.checkDeviceExist(sensorData.getDeviceId());
        sensorDataMapper.insert(sensorData);
        return sensorData;
    }

    @Override
    public void delSensorDataById(Long id) {
        sensorDataMapper.deleteById(id);
    }

    @Override
    public void updateSensorDataById(SensorData sensorData) {
        sensorDataMapper.updateById(sensorData);
    }
}
