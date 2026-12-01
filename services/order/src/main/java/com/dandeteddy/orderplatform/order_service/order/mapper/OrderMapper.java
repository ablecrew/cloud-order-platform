package com.dandeteddy.orderplatform.order_service.order.mapper;

import com.dandeteddy.orderplatform.order_service.order.dto.OrderResponse;
import com.dandeteddy.orderplatform.order_service.order.entity.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    public OrderResponse toResponse(Order o) {
        return new OrderResponse(
                o.getId(), o.getCustomerId(), o.getStatus(), o.getCurrency(),
                o.getTotalAmount(), o.getCreatedAt(),
                o.getItems().stream()
                        .map(i -> new OrderResponse.Item(i.getProductId(), i.getProductName(),
                                i.getQuantity(), i.getUnitPrice()))
                        .toList());
    }
}