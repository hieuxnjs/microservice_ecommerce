package com.hieu.microservice_order.service.impl;

import com.hieu.microservice_order.client.ProductClient;
import com.hieu.microservice_order.dto.clientDto.ProductDTO;
import com.hieu.microservice_order.dto.clientDto.ProductFilter;
import com.hieu.microservice_order.dto.request.CreateOrderReq;
import com.hieu.microservice_order.dto.request.OrderItemReq;
import com.hieu.microservice_order.dto.request.StockChangeReq;
import com.hieu.microservice_order.dto.request.StockItemReq;
import com.hieu.microservice_order.dto.respone.OrderRes;
import com.hieu.microservice_order.dto.respone.OrderSummaryRes;
import com.hieu.microservice_order.dto.respone.PageRes;
import com.hieu.microservice_order.entity.Order;
import com.hieu.microservice_order.entity.OrderItem;
import com.hieu.microservice_order.enums.OrderStatus;
import com.hieu.microservice_order.exception.ApplicationException;
import com.hieu.microservice_order.exception.ErrorCode;
import com.hieu.microservice_order.kafka.OrderEventProducer;
import com.hieu.microservice_order.kafka.event.OrderCreatedEvent;
import com.hieu.microservice_order.kafka.event.ProductLockedEvent;
import com.hieu.microservice_order.mapper.OrderMapper;
import com.hieu.microservice_order.repository.OrderRepository;
import com.hieu.microservice_order.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final ProductClient productClient;
    private final OrderEventProducer orderEventProducer;
    private final KafkaTemplate<String,Object> kafkaTemplate;

    @Override
//    @Transactional
    public OrderRes create(CreateOrderReq createOrderReq) {
        List<String> productIds = createOrderReq.getOrderItems().stream()
                .map(OrderItemReq::getProductId)
                .distinct()
                .toList();

        List<ProductDTO> products = productClient.getProductsByIds(new ProductFilter(productIds));

        Map<String, ProductDTO> productMap = new HashMap<>();
        for (ProductDTO product : products) {
            productMap.put(product.getId(), product);
        }

        Order order = new Order();
        order.setCustomerId(createOrderReq.getCustomerId());
        order.setStatus(OrderStatus.PENDING);

        BigDecimal totalAmount = BigDecimal.ZERO;
        for (OrderItemReq itemReq : createOrderReq.getOrderItems()) {
            ProductDTO product = productMap.get(itemReq.getProductId());

            if (product == null) {
                throw new ApplicationException(ErrorCode.PRODUCT_NOT_FOUND);
            }

            if (itemReq.getQuantity() > product.getStock()) {
                throw new ApplicationException(ErrorCode.INSUFFICIENT_STOCK);
            }

            OrderItem item = new OrderItem();
            item.setProductId(product.getId());
            item.setProductName(product.getName());
            item.setPrice(product.getPrice());
            item.setQuantity(itemReq.getQuantity());
            order.addItem(item);

            totalAmount = totalAmount.add(product.getPrice().multiply(BigDecimal.valueOf(itemReq.getQuantity())));
        }
        order.setTotalAmount(totalAmount);

        //dong bo
//        StockChangeReq stockReq = buildStockReq(order);
//        productClient.reserveStock(stockReq);

        Order savedOrder = orderRepository.save(order);

        //bat dong bo
        orderEventProducer.sendOrderCreated(buildOrderCreatedEvent(savedOrder));
        return orderMapper.toRes(savedOrder);
    }

    @Override
    @Transactional
    public void handleProductLocked(ProductLockedEvent event) {
        Order order = orderRepository.findById(event.getOrderId()).orElse(null);
        if (order == null) {
            log.warn("Không tìm thấy đơn {}", event.getOrderId());
            return;
        }

        if (order.getStatus() != OrderStatus.PENDING) {
            log.info("Đơn {} đang ở trạng thái {}, bỏ qua", order.getId(), order.getStatus());
            return;
        }

        if (event.isLocked()) {
            order.setStatus(OrderStatus.CONFIRMED);
        } else {
            order.setStatus(OrderStatus.CANCELLED);
            log.info("Đơn {} bị hủy, lý do: {}", order.getId(), event.getReason());
        }
    }

    @Override
    @Transactional(readOnly = true)
    public PageRes<OrderSummaryRes> getMyOrders(String customerId, OrderStatus status, Pageable pageable) {
        Page<Order> page = (status == null)
                ? orderRepository.findByCustomerId(customerId, pageable)
                : orderRepository.findByCustomerIdAndStatus(customerId, status, pageable);
        return PageRes.of(page.map(orderMapper::toSummary));
    }

    @Override
    @Transactional(readOnly = true)
    public OrderRes getMyOrder(String customerId, String orderId) {

        return orderRepository.findByIdAndCustomerId(orderId, customerId)
                .map(orderMapper::toRes)
                .orElseThrow(() -> new ApplicationException(ErrorCode.ORDER_NOT_FOUND));
    }

    @Override
    @Transactional
    public OrderRes cancel(String customerId, String orderId) {
        Order order = orderRepository.findByIdAndCustomerId(orderId, customerId)
                .orElseThrow(() -> new ApplicationException(ErrorCode.ORDER_NOT_FOUND));
        changeStatus(order, OrderStatus.CANCELLED);
        return orderMapper.toRes(order);
    }

    @Override
    @Transactional
    public OrderRes updateStatus(String orderId, OrderStatus newStatus) {
        Order order = orderRepository.findWithItemsById(orderId)
                .orElseThrow(() -> new ApplicationException(ErrorCode.ORDER_NOT_FOUND));
        changeStatus(order, newStatus);
        return orderMapper.toRes(order);
    }

    private void changeStatus(Order order, OrderStatus next) {
        if (!order.getStatus().canTransitionTo(next)) {
            throw new ApplicationException(ErrorCode.INVALID_ORDER_STATE);
        }
        order.setStatus(next);

        if (next == OrderStatus.CANCELLED) {
            productClient.releaseStock(buildStockReq(order));
        }
    }

    private StockChangeReq buildStockReq(Order order) {
        List<StockItemReq> items = new ArrayList<>();
        for (OrderItem item : order.getOrderItems()) {
            items.add(new StockItemReq(item.getProductId(), item.getQuantity()));
        }
        return new StockChangeReq(items);
    }

    private OrderCreatedEvent buildOrderCreatedEvent(Order order) {
        List<OrderCreatedEvent.Item> items = new ArrayList<>();
        for (OrderItem item : order.getOrderItems()) {
            items.add(new OrderCreatedEvent.Item(item.getProductId(), item.getQuantity()));
        }
        return new OrderCreatedEvent(order.getId(), order.getCustomerId(), items);
    }
}
