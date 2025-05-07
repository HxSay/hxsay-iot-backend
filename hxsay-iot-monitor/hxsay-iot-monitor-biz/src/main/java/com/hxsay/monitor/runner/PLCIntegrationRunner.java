package com.hxsay.monitor.runner;


import com.alibaba.fastjson2.JSONObject;
import com.hxsay.monitor.IPConverter;
import com.hxsay.monitor.config.PLCConfig;
import com.hxsay.monitor.parses.RopewayParsedMessage;
import com.hxsay.monitor.parses.RopewayMessageParser;
import com.hxsay.monitor.service.MqttService;
import com.hxsay.monitor.service.PLCService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.Future;

/**
 * 设置当Spring Boot项目启动时，就自动根据配置去连接PLC设备，并解析推送到云平台
 */
@Component
public class PLCIntegrationRunner implements CommandLineRunner {
    @Autowired
    PLCService plcService;

    @Autowired
    PLCConfig plcConfig;
    @Autowired
    MqttService mqttService;
    @Override
    public void run(String... args) throws Exception {

        List<PLCConfig.PLCInfo> connections = plcConfig.getConnections();
        connections.forEach(plcInfo -> {
            Future<byte[]> future = plcService.readPLCDataAsync(
                    plcInfo.getIpAddress(),
                    plcInfo.getRack(),
                    plcInfo.getSlot());
            try {
                byte[] bytes = future.get();
                RopewayMessageParser ropewayMessageParser = new RopewayMessageParser();
                RopewayParsedMessage ropewayParsedMessage = ropewayMessageParser.parseMessage(bytes);
                String topic = IPConverter.ipToTopic(plcInfo.getIpAddress());
                mqttService.sendMessage(JSONObject.toJSONString(ropewayParsedMessage), topic);
            } catch (Exception e) {
//                e.printStackTrace();
            }
        });
    }
}
