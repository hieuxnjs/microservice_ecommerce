package com.hieu.microservice_product.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hieu.microservice_product.kafka.event.ProductLockedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ProductEventProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public void sendProductLocked(ProductLockedEvent event) {
        try {
            String json = objectMapper.writeValueAsString(event);
            kafkaTemplate.send(KafkaTopics.PRODUCT_LOCKED, event.getOrderId(), json)
                    .whenComplete((result, ex) -> {
                        if (ex != null) {
                            log.error("Publish product_locked thất bại, orderId={}", event.getOrderId(), ex);
                        } else {
                            log.info("Đã publish product_locked, orderId={}, locked={}",
                                    event.getOrderId(), event.isLocked());
                        }
                    });
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Không chuyển được event sang JSON", e);
        }
    }
}
