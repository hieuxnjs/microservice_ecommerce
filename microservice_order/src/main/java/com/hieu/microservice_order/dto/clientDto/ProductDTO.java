package com.hieu.microservice_order.dto.clientDto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
public class ProductDTO implements Serializable {
    private String id;
    private String name;
    private BigDecimal price;

    @JsonProperty("quantityStock")
    private Integer stock;

    private String categoryId;
}
