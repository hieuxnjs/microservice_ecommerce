package com.hieu.microservice_product.config;

import com.hieu.microservice_product.kafka.KafkaTopics;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

// config/KafkaTopicConfig.java
@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic productLockedTopic() {
        return TopicBuilder.name(KafkaTopics.PRODUCT_LOCKED)
                .partitions(3)
                .replicas(1)
                .build();
    }
}