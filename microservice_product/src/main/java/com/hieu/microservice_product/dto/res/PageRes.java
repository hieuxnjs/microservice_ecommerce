package com.hieu.microservice_product.dto.res;

import org.springframework.data.domain.Page;

import java.util.List;

public record PageRes<T>(List<T> content, int page, int size, long totalElements, int totalPages) {
    public static <T> PageRes<T> of(Page<T> p) {
        return new PageRes<>(p.getContent(), p.getNumber(), p.getSize(), p.getTotalElements(), p.getTotalPages());
    }
}