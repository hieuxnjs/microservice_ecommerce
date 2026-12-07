package com.hieu.microservice_product.dto.res;

import java.time.Instant;

public record CategoryRes(String id, String name, String parentId, Instant createdDate, Instant lastModifiedDate) {}
