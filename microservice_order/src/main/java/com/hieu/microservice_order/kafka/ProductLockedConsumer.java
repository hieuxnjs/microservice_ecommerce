package com.hieu.microservice_order.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hieu.microservice_order.kafka.event.KafkaTopics;
import com.hieu.microservice_order.kafka.event.ProductLockedEvent;
import com.hieu.microservice_order.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.retrytopic.TopicSuffixingStrategy;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Component;


@Slf4j
@Component
@RequiredArgsConstructor
public class ProductLockedConsumer {

    private final ObjectMapper objectMapper;
    private final OrderService orderService;


    @RetryableTopic(
            attempts = "4",
            backoff = @Backoff(delay = 2000, multiplier = 2.0),
            exclude = {JsonProcessingException.class}
    )
    @KafkaListener(topics = KafkaTopics.PRODUCT_LOCKED)
    public void onProductLocked(String message) throws JsonProcessingException {
        log.info("Nhận product_locked: {}", message);
        ProductLockedEvent event = objectMapper.readValue(message, ProductLockedEvent.class);
        orderService.handleProductLocked(event);
    }
}