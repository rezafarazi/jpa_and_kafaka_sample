package com.example.demo.Services.Kafka;

import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService
{

    private static final Logger log = LoggerFactory.getLogger(KafkaConsumerService.class);

    @KafkaListener(topics = "KLogTopic",groupId = "kafkatest_group")
    public void listing(String message){
        log.info("Message recevied : "+message);
    }

}
