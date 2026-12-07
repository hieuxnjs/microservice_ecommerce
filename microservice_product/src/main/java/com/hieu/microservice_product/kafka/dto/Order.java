package com.hieu.microservice_product.kafka.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.math.BigDecimal;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class Order {

    private String id;

    private String customerId;

    private OrderStatus status;

    private BigDecimal totalAmount;


}

