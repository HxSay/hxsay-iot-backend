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

    @Scheduled(cron = "0 * * * * *")
    public void sendRopewayMessagePeriodically() {
        String ropewayTopic = "ropeway_topic";
        mqttService.sendMessage(ropewayMessage,  ropewayTopic);
        System.out.println("ropeway_topic send to mqtt!");
    }

    @Scheduled(cron = "0 * * * * *")
    public void sendWeatherMessagePeriodically() {
        String weatherTopic = "weather_topic";
        mqttService.sendMessage(weatherMessage,  weatherTopic);
    }

    @Scheduled(cron = "0 * * * * *")
    public void sendGroundMessagePeriodically() {
        String groundTopic = "ground_topic";
        mqttService.sendMessage(groundMessage,  groundTopic);
    }

    String ropewayMessage = "{\n" +
            "    \"msg\": \"success\",\n" +
            "    \"code\": 200,\n" +
            "    \"data\": [\n" +
            "        {\n" +
            "            \"ropewayId\": \"2\",//索道id\n" +
            "            \"ssId\": \"3\",//吊厢id\n" +
            "            \"latitude\": \"301248087\",//纬度\n" +
            "            \"longitude\": \"1181676629\",//经度\n" +
            "            \"ellipsoidAltitude\": \"157353\",//椭球高度\n" +
            "            \"altitude\": \"157226\",//海拔高度\n" +
            "            \"northSpeed\": \"-308\",//北向速度\n" +
            "            \"eastSpeed\": \"-13\",//东向速度\n" +
            "            \"southSpeed\": \"154\",//南向速度\n" +
            "            \"speed\": \"344\",//三位合速度\n" +
            "            \"distance\": \"37234648\",//距离\n" +
            "            \"rollAngle\": \"123\",//滚角\n" +
            "            \"pitchAngle\": \"-140\",//俯仰角\n" +
            "            \"courseAngle\": \"18548\",//航向角\n" +
            "            \"createTime\": \"2023-06-30 06:41:17\",//数据时间\n" +
            "\n" +
            "        },\n" +
            "        {\n" +
            "            \"ropewayId\": \"2\",\n" +
            "            \"ssId\": \"7\",\n" +
            "            \"latitude\": \"301038545\",\n" +
            "            \"longitude\": \"1181654303\",\n" +
            "            \"ellipsoidAltitude\": \"69617\",\n" +
            "            \"altitude\": \"69490\",\n" +
            "            \"northSpeed\": \"0\",\n" +
            "            \"eastSpeed\": \"0\",\n" +
            "            \"southSpeed\": \"0\",\n" +
            "            \"speed\": \"30\",\n" +
            "            \"distance\": \"223117\",\n" +
            "            \"rollAngle\": \"11\",\n" +
            "            \"pitchAngle\": \"-22\",\n" +
            "            \"courseAngle\": \"9005\",\n" +
            "            \"createTime\": \"2023-06-29 01:12:30\",\n" +
            "        }\n" +
            "    ]\n" +
            "}";

    String weatherMessage =  "{\n" +
            "    \"msg\": \"success\",\n" +
            "    \"code\": 200,\n" +
            "    \"data\": [\n" +
            "        {\n" +
            "            \"ropewayId\": \"2\",//索道id，固定为2\n" +
            "            \"wetherStationId\": \"1\",//气象站id\n" +
            "            \"environmentTemperature\": 24.0,//环境温度\n" +
            "            \"environmentHumidity\": 83.2,//环境湿度\n" +
            "            \"airPressure\": 897.2,//气压\n" +
            "            \"windDirectionInstantaneousValue\": 322,//风向瞬时值\n" +
            "            \"windSpeedInstantaneousValue\": 2.2,//风速瞬时值\n" +
            "            \"createTime\": \"2023-07-03 10:00:01\",//数据包时间\n" +
            "\n" +
            "        },\n" +
            "        {\n" +
            "            \"ropewayId\": \"2\",\n" +
            "            \"wetherStationId\": \"1\",\n" +
            "            \"environmentTemperature\": 19.6,\n" +
            "            \"environmentHumidity\": 100.0,\n" +
            "            \"airPressure\": 850.5,\n" +
            "            \"windDirectionInstantaneousValue\": 111,\n" +
            "            \"windSpeedInstantaneousValue\": 0.5,\n" +
            "            \"createTime\": \"2023-07-03 10:00:00\",\n" +
            "\n" +
            "        }\n" +
            "    ]\n" +
            "}";

    String groundMessage =            "{\n" +
            "    \"msg\": \"success\",        \n" +
            "    \"code\": 200, //200表示正常，其它表示异常\n" +
            "    \"data\": [\n" +
            "        {\n" +
            "            \"serialServerId\": \"yuping_groundresis_1_1\", //忽略，填空值\n" +
            "            \"groundResisId\": \"01\",        //接地电阻id\n" +
            "            \"groundResisType\": \"03\",        //接地电阻类型\n" +
            "            \"msgLen\": 2,        //消息长度\n" +
            "            \"groundResisValue\": \"2\", //接地电阻值\n" +
            "            \"crcCode\": \"3985\",        //crc校验码\n" +
            "            \"createTime\": \"2023-07-02 14:30:53\", //数据包时间\n" +
            "            \"ropewayId\": \"2\",  //索道id，固定为2\n" +
            "        },\n" +
            "                {\n" +
            "            \"serialServerId\": \"yuping_groundresis_1_1\",\n" +
            "            \"groundResisId\": \"01\",\n" +
            "            \"groundResisType\": \"03\",\n" +
            "            \"msgLen\": 2,\n" +
            "            \"groundResisValue\": \"2\",\n" +
            "            \"crcCode\": \"3985\",\n" +
            "            \"createTime\": \"2023-07-02 14:30:53\",\n" +
            "            \"ropewayId\": \"2\",\n" +
            "                        \"pureData\": \"\" \n" +
            "        }\n" +
            "    ]\n" +
            "}";
}
