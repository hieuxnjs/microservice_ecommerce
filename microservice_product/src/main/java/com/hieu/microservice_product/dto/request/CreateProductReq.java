package com.hieu.microservice_product.dto.request;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
public class CreateProductReq implements Serializable {

    @NotBlank
    @Size(max = 150)
    private String name;

    @NotNull
    @Positive
    private BigDecimal price;

    @NotNull
    @PositiveOrZero
    private Integer quantityStock;

    @NotBlank
    private String categoryId;
}
