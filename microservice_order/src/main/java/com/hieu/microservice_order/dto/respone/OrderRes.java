package com.hieu.microservice_order.dto.respone;

import com.hieu.microservice_order.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record OrderRes(String id, String customerId, OrderStatus status, BigDecimal totalAmount,
                       List<OrderItemRes> items, Instant createdDate, Instant lastModifiedDate) {}
