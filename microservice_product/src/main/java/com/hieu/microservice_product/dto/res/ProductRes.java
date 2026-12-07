package com.hieu.microservice_product.dto.res;

import java.math.BigDecimal;
import java.time.Instant;

public record ProductRes(String id, String name, BigDecimal price, Integer quantityStock,
                         String categoryId, Instant createdDate, Instant lastModifiedDate) {}