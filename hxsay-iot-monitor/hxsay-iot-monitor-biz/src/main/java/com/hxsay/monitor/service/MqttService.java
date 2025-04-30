package com.hxsay.monitor.service;

import com.mysql.cj.protocol.MessageHeader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class MqttService {

    @Autowired
    private MessageChannel mqttOutputChannel;

    @Autowired
    private MessageChannel mqttInputChannel;

    /**
     * 向MQTT消息队列发送消息
     * @param message 需要推送的消息
     */
    public void sendMessage(String message,String topic) {
        Map<String,Object> headers = new HashMap<>();
        headers.put("mqtt_topic", topic);
        mqttOutputChannel.send(MessageBuilder.
                withPayload(message).
                setHeaders(MessageHeaderAccessor.fromMap(headers)).
                build());
    }

    /**
     * 消费指定topic的消息
     */
    public void consumeMessage(String topic) {
        mqttInputChannel.send(MessageBuilder
                .withPayload("")
                .setHeader("mqtt_topic",topic)
                .build());
    }
}