package com.hieu.microservice_product.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
public class StockItemReq implements Serializable {
    @NotBlank
    private String productId;

    @NotNull
    @Positive
    private Integer quantity;
}
