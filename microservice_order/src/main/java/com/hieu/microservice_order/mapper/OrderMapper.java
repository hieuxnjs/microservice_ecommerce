package com.hieu.microservice_order.mapper;

import com.hieu.microservice_order.dto.respone.OrderItemRes;
import com.hieu.microservice_order.dto.respone.OrderRes;
import com.hieu.microservice_order.dto.respone.OrderSummaryRes;
import com.hieu.microservice_order.entity.Order;
import com.hieu.microservice_order.entity.OrderItem;
import com.hieu.microservice_order.kafka.event.OrderCreatedEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(source = "orderItems", target = "items")
    OrderRes toRes(Order order);

    @Mapping(target = "subtotal",
            expression = "java(item.getPrice().multiply(java.math.BigDecimal.valueOf(item.getQuantity())))")
    OrderItemRes toItemRes(OrderItem item);

    OrderSummaryRes toSummary(Order order);

    OrderCreatedEvent toEvent(Order order);
}
