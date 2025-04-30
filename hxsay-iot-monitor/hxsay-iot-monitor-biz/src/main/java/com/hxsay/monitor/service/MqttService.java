package com.hxsay.monitor.service;

import com.mysql.cj.protocol.MessageHeader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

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


    /**
     * 批量消费指定topic的消息
     * @param topics 需要消费的topics列表
     */
    public void comsumeMessageConcurrently(List<String> topics){
        // 创建线程池
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                topics.size(),  //核心线程数
                topics.size(),  //最大线程数
                0L,              //线程空闲时间
                TimeUnit.MILLISECONDS, //时间单位
                new LinkedBlockingQueue<Runnable>()); //阻塞任务队列
        // 遍历topics列表，并发消费消息
        topics.forEach(topic -> {
            executor.execute(() -> {
                consumeMessage(topic);
            });
        });
        //等待所有任务完成，关闭线程池
        executor.shutdown();
    }
}