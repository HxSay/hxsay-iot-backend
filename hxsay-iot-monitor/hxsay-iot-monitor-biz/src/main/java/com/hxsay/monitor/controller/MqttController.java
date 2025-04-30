package com.hxsay.monitor.controller;

import com.hxsay.monitor.service.MqttService;
import hxsay.iot.common.domain.entity.CommonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MqttController {

    @Autowired
    private MqttService mqttService;

    @GetMapping("/send")
    public CommonResult<String> sendMessage() {
        String message = "Hello, MQTT!";
        mqttService.sendMessage(message, "testTopic");
        return CommonResult.success("Message sent: " + message);
    }
}