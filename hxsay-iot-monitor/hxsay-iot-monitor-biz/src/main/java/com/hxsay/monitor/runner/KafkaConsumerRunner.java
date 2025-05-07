package com.hxsay.monitor.runner;

import com.alibaba.fastjson2.JSONObject;
import hxsay.iot.common.mongodb.MongoConstants;
import hxsay.iot.common.mongodb.service.HxMongoUtils;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.listener.ConcurrentMessageListenerContainer;
import org.springframework.kafka.listener.ContainerProperties;
import org.springframework.kafka.listener.MessageListener;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

/**
 * kafka消费者服务，普通消费线程模型,Spring Boot启动时运行
 */
//@Service
public class KafkaConsumerRunner implements CommandLineRunner {

    @Autowired
    ConsumerFactory<String, String> consumerFactory;
    @Autowired
    HxMongoUtils mongoUtils;

    private static final int BATCH_SIZE = 5;
    List<Document> batch = new ArrayList<>();

    private final ExecutorService monogoExecutor = Executors.newFixedThreadPool(5);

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
        //1、批量插入，降低Mongdb的IO频率
        container.setupMessageListener(
                (MessageListener<String, String>) data -> {
                    System.out.println("consume message:" + topic + ":" + data.value());
                    JSONObject jsonObject = JSONObject.parseObject(data.value());
                    Document document = Document.parse(JSONObject.toJSONString(jsonObject));
                    batch.add(document);
                    if (batch.size() >= BATCH_SIZE) {
                        monogoExecutor.submit(() -> {
                            mongoUtils.insertMany(
                                    MongoConstants.IOT_DATABASE,
                                    topic,
                                    batch
                            );
                            batch.clear();
                        });
                    }
                }
        );
        container.start();
    }
}