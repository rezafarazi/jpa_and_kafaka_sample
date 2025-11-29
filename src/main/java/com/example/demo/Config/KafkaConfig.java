package com.example.demo.Config;

import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaAdmin;

import java.util.HashMap;
import java.util.Objects;

@Configuration
public class KafkaConfig
{

    private String KafkaBootstrapServer = "localhost:9092";
    private String Topic = "KLogTopic";

    @Bean
    public KafkaAdmin KafkaAdmin(){
        var config = new HashMap<String, Object>();
        config.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG,KafkaBootstrapServer);
        return new KafkaAdmin(config);
    }


    @Bean
    public NewTopic LogTopic(){
        return new NewTopic(Topic,3,(short) 1);    }

}
