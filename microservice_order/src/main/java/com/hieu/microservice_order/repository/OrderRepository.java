package com.hieu.microservice_order.repository;

import com.hieu.microservice_order.entity.Order;
import com.hieu.microservice_order.enums.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, String> {

    Page<Order> findByCustomerId(String customerId, Pageable pageable);

    Page<Order> findByCustomerIdAndStatus(String customerId, OrderStatus status, Pageable pageable);

    @EntityGraph(attributePaths = "orderItems")
    Optional<Order> findByIdAndCustomerId(String id, String customerId);

    @EntityGraph(attributePaths = "orderItems")
    Optional<Order> findWithItemsById(String id);
}
