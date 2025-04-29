package com.hxsay.monitor.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
public class MqttService {

    @Autowired
    private MessageChannel mqttOutputChannel;

    /**
     * 向MQTT消息队列发送消息
     * @param message
     */
    public void sendMessage(String message) {
        mqttOutputChannel.send(MessageBuilder.withPayload(message).build());
    }
}