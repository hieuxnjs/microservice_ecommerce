package com.hieu.microservice_order.service;

import com.hieu.microservice_order.dto.request.CreateOrderReq;
import com.hieu.microservice_order.dto.respone.OrderRes;
import com.hieu.microservice_order.dto.respone.OrderSummaryRes;
import com.hieu.microservice_order.dto.respone.PageRes;
import com.hieu.microservice_order.enums.OrderStatus;
import com.hieu.microservice_order.kafka.event.ProductLockedEvent;

import org.springframework.data.domain.Pageable;

public interface OrderService {
    OrderRes create(CreateOrderReq createOrderReq);
    PageRes<OrderSummaryRes> getMyOrders(String customerId, OrderStatus status, Pageable pageable);
    OrderRes getMyOrder(String customerId, String orderId);
    OrderRes cancel(String customerId, String orderId);
    OrderRes updateStatus(String orderId, OrderStatus newStatus);
    void handleProductLocked(ProductLockedEvent event);
}
