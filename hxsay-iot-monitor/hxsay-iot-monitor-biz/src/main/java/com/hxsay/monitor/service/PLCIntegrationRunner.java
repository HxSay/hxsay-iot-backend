package com.hxsay.monitor.service;


import com.hxsay.monitor.config.PLCConfig;
import com.hxsay.monitor.parses.PLCMsgParser;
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
    @Override
    public void run(String... args) throws Exception {

        List<PLCConfig.PLCInfo> connections = plcConfig.getConnections();
        connections.forEach(plcInfo -> {
            Future<byte[]> future = plcService.readPLCDataAsync(plcInfo.getIpAddress(), plcInfo.getRack(), plcInfo.getSlot());
            try {
                byte[] bytes = future.get();
                PLCMsgParser plcMsgParser = new PLCMsgParser();
                plcMsgParser.parseMessage(bytes);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
