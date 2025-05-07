package com.hxsay.monitor.runner;

import com.hxsay.monitor.service.MockMqttService;
import com.mysql.cj.log.LogFactory;
import hxsay.iot.common.mongodb.MongoConstants;
import hxsay.iot.common.mongodb.service.HxMongoUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.bson.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.kafka.core.reactive.ReactiveKafkaConsumerTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
public class ReactiveKafkaConsumer implements CommandLineRunner {

    Logger logger = LoggerFactory.getLogger(ReactiveKafkaConsumer.class);
    @Autowired
    HxMongoUtils  hxMongoUtils;

    @Value("${spring.kafka.topics}")
    private String topics;
    public static final int BATCH_SIZE = 5;

    private static ConcurrentHashMap<String, List<Document>> batchMap = new ConcurrentHashMap<>();


    /**
     * 在bean初始化的时候去初始化batchMap
     */
    @PostConstruct
    public void initBatchMap(){
        List<String> topicList = List.of(topics.split(","));
        topicList.forEach(topic->{
            batchMap.put(topic,new ArrayList<>());
        });
    }
    @Autowired
    private ReactiveKafkaConsumerTemplate<String, String> reactiveKafkaConsumerTemplate;

    public Flux<Mono<Boolean>> consumeMessage() {

        return reactiveKafkaConsumerTemplate.receiveAutoAck()
                .subscribeOn(Schedulers.boundedElastic())
                .map(this::handleMessage)
                .doOnError(
                        throwable -> {
                            logger.error("消息Reactive模型消费错误:{}",throwable.getMessage());
                        }
                );

    }

    private Mono<Boolean> handleMessage(ConsumerRecord<String,String> message){
        try{
            String topic = message.topic();
            String value = message.value();
            System.out.println("reactive consume message:" + topic + ":" + value);
            List<Document> batch = batchMap.get(topic);
            batch.add(Document.parse(value));
            if(batch.size()>=BATCH_SIZE){
                hxMongoUtils.savteDataWeeklySafty(
                        MongoConstants.IOT_DATABASE,
                        topic,
                        batch
                );
            }
            return Mono.just(true);
        }catch (Exception e){
            return Mono.error(e);
        }
    }

    @Override
    public void run(String... args) throws Exception {
        consumeMessage().subscribe(
                Mono::subscribe
        );
    }
}
