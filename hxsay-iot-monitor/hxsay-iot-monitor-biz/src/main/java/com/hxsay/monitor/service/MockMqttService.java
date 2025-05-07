package com.hxsay.monitor.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class MockMqttService {
    @Autowired
    private MqttService mqttService;
    public static final String groundTopic = "ground_topic";
    public static final String weatherTopic = "weather_topic";
    public static final String ropewayTopic = "ropeway_topic";




    @Scheduled(cron = "* * * * * *")
    public void sendRopewayMessagePeriodically() {
        mqttService.sendMessage(ropewayMessage,  ropewayTopic);
        System.out.println("ropeway_topic send to mqtt!");
    }

    @Scheduled(cron = "* * * * * *")
    public void sendWeatherMessagePeriodically() {
        mqttService.sendMessage(weatherMessage,  weatherTopic);
    }

    @Scheduled(cron = "* * * * * *")
    public void sendGroundMessagePeriodically() {
        mqttService.sendMessage(groundMessage,  groundTopic);
    }

    String ropewayMessage = "{\"msg\":\"success\",\"code\":200,\"data\":[{\"ropewayId\":\"2\",\"ssId\":\"3\",\"latitude\":\"301248087\",\"longitude\":\"1181676629\",\"ellipsoidAltitude\":\"157353\",\"altitude\":\"157226\",\"northSpeed\":\"-308\",\"eastSpeed\":\"-13\",\"southSpeed\":\"154\",\"speed\":\"344\",\"distance\":\"37234648\",\"rollAngle\":\"123\",\"pitchAngle\":\"-140\",\"courseAngle\":\"18548\",\"createTime\":\"2023-06-30 06:41:17\"},{\"ropewayId\":\"2\",\"ssId\":\"7\",\"latitude\":\"301038545\",\"longitude\":\"1181654303\",\"ellipsoidAltitude\":\"69617\",\"altitude\":\"69490\",\"northSpeed\":\"0\",\"eastSpeed\":\"0\",\"southSpeed\":\"0\",\"speed\":\"30\",\"distance\":\"223117\",\"rollAngle\":\"11\",\"pitchAngle\":\"-22\",\"courseAngle\":\"9005\",\"createTime\":\"2023-06-29 01:12:30\"}]}";

    String weatherMessage = "{\"msg\":\"success\",\"code\":200,\"data\":[{\"ropewayId\":\"2\",\"wetherStationId\":\"1\",\"environmentTemperature\":24.0,\"environmentHumidity\":83.2,\"airPressure\":897.2,\"windDirectionInstantaneousValue\":322,\"windSpeedInstantaneousValue\":2.2,\"createTime\":\"2023-07-03 10:00:01\"},{\"ropewayId\":\"2\",\"wetherStationId\":\"1\",\"environmentTemperature\":19.6,\"environmentHumidity\":100.0,\"airPressure\":850.5,\"windDirectionInstantaneousValue\":111,\"windSpeedInstantaneousValue\":0.5,\"createTime\":\"2023-07-03 10:00:00\"}]}";

    String groundMessage = "{\"msg\":\"success\",\"code\":200,\"data\":[{\"serialServerId\":\"yuping_groundresis_1_1\",\"groundResisId\":\"01\",\"groundResisType\":\"03\",\"msgLen\":2,\"groundResisValue\":\"2\",\"crcCode\":\"3985\",\"createTime\":\"2023-07-02 14:30:53\",\"ropewayId\":\"2\"},{\"serialServerId\":\"yuping_groundresis_1_1\",\"groundResisId\":\"01\",\"groundResisType\":\"03\",\"msgLen\":2,\"groundResisValue\":\"2\",\"crcCode\":\"3985\",\"createTime\":\"2023-07-02 14:30:53\",\"ropewayId\":\"2\",\"pureData\":\"\"}]}";
}
