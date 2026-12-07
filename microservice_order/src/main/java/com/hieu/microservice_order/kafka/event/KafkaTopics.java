package com.hieu.microservice_order.kafka.event;

// kafka/KafkaTopics.java
public final class KafkaTopics {
    public static final String ORDER_CREATED = "order_created";
    public static final String PRODUCT_LOCKED = "product_locked";

    private KafkaTopics() {}
}
