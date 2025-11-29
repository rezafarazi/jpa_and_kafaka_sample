package com.example.demo.Services.Kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService
{

    private static final Logger log = LoggerFactory.getLogger(KafkaProducerService.class);

    private final KafkaTemplate<String,String> kafkaTemplate;

    private String Topic = "KLogTopic";

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate)
    {
        this.kafkaTemplate = kafkaTemplate;
    }


    public void SendMessage(String message){
        log.info("Sending : "+message);
        kafkaTemplate.send(Topic,message);
    }

}
