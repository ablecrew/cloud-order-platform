package com.dandeteddy.orderplatform.order_service.order.repository;

import com.dandeteddy.orderplatform.order_service.order.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {

    List<Order> findByCustomerId(UUID customerId);
}