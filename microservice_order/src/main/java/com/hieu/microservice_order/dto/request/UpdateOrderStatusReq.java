package com.hieu.microservice_order.dto.request;

import com.hieu.microservice_order.enums.OrderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
public class UpdateOrderStatusReq implements Serializable {
    @NotNull
    private OrderStatus status;
}
