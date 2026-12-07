package com.hieu.microservice_order.controller;

import com.hieu.microservice_order.dto.request.CreateOrderReq;
import com.hieu.microservice_order.dto.request.UpdateOrderStatusReq;
import com.hieu.microservice_order.dto.respone.BaseRespone;
import com.hieu.microservice_order.dto.respone.OrderRes;
import com.hieu.microservice_order.dto.respone.OrderSummaryRes;
import com.hieu.microservice_order.dto.respone.PageRes;
import com.hieu.microservice_order.enums.OrderStatus;
import com.hieu.microservice_order.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/orders")
public class OrderController {

    private static final String USER_HEADER = "X-User-Id";

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<BaseRespone<OrderRes>> create(@RequestBody @Valid CreateOrderReq createOrderReq) {
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(new BaseRespone<>(orderService.create(createOrderReq), "Đơn hàng đang được xử lý"));
    }

    @GetMapping
    public ResponseEntity<BaseRespone<PageRes<OrderSummaryRes>>> getMyOrders(
            @RequestHeader(USER_HEADER) String userId,
            @RequestParam(required = false) OrderStatus status,
            @PageableDefault(size = 20, sort = "createdDate", direction = Sort.Direction.DESC) Pageable pageable) {
        return ResponseEntity.ok(BaseRespone.success(orderService.getMyOrders(userId, status, pageable)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseRespone<OrderRes>> getMyOrder(
            @RequestHeader(USER_HEADER) String userId, @PathVariable String id) {
        return ResponseEntity.ok(BaseRespone.success(orderService.getMyOrder(userId, id)));
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<BaseRespone<OrderRes>> cancel(
            @RequestHeader(USER_HEADER) String userId, @PathVariable String id) {
        return ResponseEntity.ok(BaseRespone.success(orderService.cancel(userId, id)));
    }


    @PatchMapping("/{id}/status")
    public ResponseEntity<BaseRespone<OrderRes>> updateStatus(
            @PathVariable String id, @RequestBody @Valid UpdateOrderStatusReq req) {
        return ResponseEntity.ok(BaseRespone.success(orderService.updateStatus(id, req.getStatus())));
    }
}