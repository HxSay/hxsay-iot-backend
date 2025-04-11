package com.hxsay.device.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.device.dao.pojo.SensorData;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author hxsay
 * @since 2025-04-08
 */
public interface ISensorDataService extends IService<SensorData> {
    public SensorData addSensorData(SensorData sensorData);
    public void delSensorDataById(Long id);
    public void updateSensorDataById(SensorData sensorData);

}
