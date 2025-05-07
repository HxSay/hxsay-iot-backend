package com.hxsay.monitor.service;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.listener.ConcurrentMessageListenerContainer;
import org.springframework.kafka.listener.ContainerProperties;
import org.springframework.kafka.listener.MessageListener;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * kafka消费者服务，普通消费线程模型,Spring Boot启动时运行
 */
@Service
public class KafkaConsumerRunner implements CommandLineRunner {

    @Autowired
    ConsumerFactory<String, String> consumerFactory;

    @Override
    public void run(String... args) throws Exception {
        List<String> topics = Arrays.asList("ropeway_topic","weather_topic","ground_topic");
        //创建一个线程池，topic数量和线程数量相同
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                topics.size(),  //核心线程数
                topics.size(),  //最大线程数
                0L,              //线程空闲时间
                TimeUnit.MILLISECONDS, //时间单位
                new LinkedBlockingQueue<Runnable>());
        // 遍历topics列表，并发消费消息
        topics.forEach(topic -> {
            executor.execute(() -> {
                startConsume(topic);
            });
        });
    }

    void startConsume(String topic) {
        ConcurrentKafkaListenerContainerFactory<String, String> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory);
        ConcurrentMessageListenerContainer<String, String> container = factory.createContainer(topic);
        container.setupMessageListener(
                (MessageListener<String, String>) data -> {
                    System.out.println("consume message:" + topic + ":" + data.value());
                    //todo 持久化数据到MongoDB
                }
        );
        container.start();
    }
}