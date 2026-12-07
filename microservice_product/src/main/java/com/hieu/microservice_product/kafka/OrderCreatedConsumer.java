package com.hieu.microservice_product.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hieu.microservice_product.exception.ApplicationException;
import com.hieu.microservice_product.kafka.event.OrderCreatedEvent;
import com.hieu.microservice_product.kafka.event.ProductLockedEvent;
import com.hieu.microservice_product.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderCreatedConsumer {

    private final ObjectMapper objectMapper;
    private final ProductService productService;
    private final ProductEventProducer productEventProducer;



    @RetryableTopic(
            attempts = "4",
            backoff = @Backoff(delay = 2000, multiplier = 2.0),
            exclude = {JsonProcessingException.class}
    )
    @KafkaListener(topics = KafkaTopics.ORDER_CREATED)
    public void onOrderCreated(String message) throws JsonProcessingException {
        log.info("Nhận order_created: {}", message);
        OrderCreatedEvent event = objectMapper.readValue(message, OrderCreatedEvent.class);

        ProductLockedEvent result;
        try {
            productService.lockStock(event);
            result = new ProductLockedEvent(event.getOrderId(), true, null);
        } catch (ApplicationException e) {
            result = new ProductLockedEvent(event.getOrderId(), false, e.getMessage());
        }

        productEventProducer.sendProductLocked(result);
    }
}
