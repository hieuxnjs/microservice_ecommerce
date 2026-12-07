package com.hieu.microservice_order.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
public class OrderItemReq implements Serializable {
    @NotBlank
    private String productId;

    @NotNull
    @Positive
    private Integer quantity;

}
