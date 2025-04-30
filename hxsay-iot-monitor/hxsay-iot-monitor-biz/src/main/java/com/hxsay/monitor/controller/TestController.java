package com.hxsay.monitor.controller;

import com.hxsay.monitor.service.MqttService;
import hxsay.iot.common.domain.entity.CommonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Autowired
    private MqttService mqttService;

    @Autowired
    private KafkaTemplate<String,String> kafkaTemplate;

    @GetMapping("/send")
    public CommonResult<String> sendMessage() {
        String message = "Hello, MQTT!";
        mqttService.sendMessage(message, "testTopic");
        return CommonResult.success("Message sent: " + message);
    }

    @GetMapping("/sendKafkaMsg")
    public CommonResult<String> sendKafkaMsg() {
        String message = "Hello, Kafka!";
        kafkaTemplate.send("test-topic", message);
        return CommonResult.success("Message sent: " + message);
    }

    @GetMapping("/consumeMqtt")
    public CommonResult<String> consumeMqtt() {
        mqttService.consumeMessage("ropeway_topic");
        return CommonResult.success("ropeway_topic message consumed!");
    }
}