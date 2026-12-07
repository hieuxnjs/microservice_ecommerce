package com.hieu.microservice_order.dto.respone;

import com.hieu.microservice_order.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.Instant;

public record OrderSummaryRes(String id, OrderStatus status, BigDecimal totalAmount, Instant createdDate) {}
