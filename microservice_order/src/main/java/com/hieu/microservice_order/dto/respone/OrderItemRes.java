package com.hieu.microservice_order.dto.respone;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

public record OrderItemRes(String id, String productId, String productName,
                           BigDecimal price, Integer quantity, BigDecimal subtotal) {}
