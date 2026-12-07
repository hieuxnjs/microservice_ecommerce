package com.hieu.microservice_order.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hieu.microservice_order.kafka.event.KafkaTopics;
import com.hieu.microservice_order.kafka.event.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

// kafka/OrderEventProducer.java
@Slf4j
@Component
@RequiredArgsConstructor
public class OrderEventProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public void sendOrderCreated(OrderCreatedEvent event) {
        try {
            String json = objectMapper.writeValueAsString(event);

            kafkaTemplate.send(KafkaTopics.ORDER_CREATED, event.getOrderId(), json)
                    .whenComplete((result, ex) -> {
                        if (ex != null) {
                            log.error("Gửi order.created thất bại, orderId={}", event.getOrderId(), ex);
                        } else {
                            log.info("Đã gửi order.created, orderId={}", event.getOrderId());
                        }
                    });
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Không chuyển được event sang JSON", e);
        }
    }
}
