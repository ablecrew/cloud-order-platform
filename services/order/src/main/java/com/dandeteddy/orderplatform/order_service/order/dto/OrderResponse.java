package com.dandeteddy.orderplatform.order_service.order.dto;

import com.dandeteddy.orderplatform.order_service.order.entity.OrderStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record OrderResponse(
        UUID id,
        UUID customerId,
        OrderStatus status,
        String currency,
        BigDecimal totalAmount,
        Instant createdAt,
        List<Item> items) {

    public record Item(UUID productId, String productName, int quantity, BigDecimal unitPrice) {
    }
}