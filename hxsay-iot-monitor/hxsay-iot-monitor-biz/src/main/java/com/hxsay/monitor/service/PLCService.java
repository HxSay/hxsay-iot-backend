package com.hxsay.monitor.service;

import com.github.s7connector.api.DaveArea;
import com.github.s7connector.api.S7Connector;
import com.github.s7connector.api.factory.S7ConnectorFactory;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Service
@Slf4j
public class PLCService {
    Logger logger = LoggerFactory.getLogger(PLCService.class);
    /**
     * 新建一个固定数量的线程池
     */
    private final ExecutorService executorService =
            Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());

    /**
     * 异步读取plc数据信息
     */

    public Future<byte[]> readPLCDataAsync(String ipAddress,int rack,int solt) {
        return executorService.submit(() -> {
            S7Connector connector = S7ConnectorFactory
                    .buildTCPConnector()
                    .withHost(ipAddress)
                    .withRack(rack)
                    .withSlot(solt)
                    .build();
            byte[] buffer = new byte[1024];
            try{
                DaveArea area = DaveArea.DB;
                buffer = connector.read( area, 0, 1024,0);
                logger.info("读取数据成功");
            }catch (Exception e){
                e.printStackTrace();
            }finally {
                if(connector!=null){
                    try{
                        connector.close();
                    }catch (Exception e){
                        logger.error("关闭连接失败");
                    }
                }
            }
            return buffer;
        });
    }

}
