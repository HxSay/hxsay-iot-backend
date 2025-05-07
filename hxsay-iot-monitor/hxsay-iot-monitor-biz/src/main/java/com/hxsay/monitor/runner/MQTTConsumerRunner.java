package com.hxsay.monitor.runner;

import com.hxsay.monitor.config.MqttConfigProperties;
import com.hxsay.monitor.service.MqttService;
import hxsay.iot.common.kafka.config.KafkaConfigProperties;
import hxsay.iot.common.minio.config.MinioConfigProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MQTTConsumerRunner implements CommandLineRunner {
    @Autowired
    private MqttConfigProperties mqttConfigProperties;
    @Autowired
    MqttService mqttService;

    @Override
    public void run(String... args) throws Exception {
        //获取需要消费的主题
        String[] topics = mqttConfigProperties.getInboundTopics();
        //调用多线程的方式进行消费
        mqttService.comsumeMessageConcurrently(List.of(topics));
    }
}
