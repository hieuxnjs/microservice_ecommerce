package com.hieu.microservice_product.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
public class StockChangeReq implements Serializable {
    @NotEmpty
    @Valid
    private List<StockItemReq> items;
}
