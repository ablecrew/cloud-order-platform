package com.dandeteddy.orderplatform.order_service.order.service;

import com.dandeteddy.orderplatform.order_service.order.dto.CreateOrderRequest;
import com.dandeteddy.orderplatform.order_service.order.dto.OrderResponse;
import com.dandeteddy.orderplatform.order_service.order.entity.Order;
import com.dandeteddy.orderplatform.order_service.order.exception.OrderNotFoundException;
import com.dandeteddy.orderplatform.order_service.order.mapper.OrderMapper;
import com.dandeteddy.orderplatform.order_service.order.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final OrderMapper mapper;

    public OrderService(OrderRepository repository, OrderMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public OrderResponse create(CreateOrderRequest request) {
        Order order = Order.create(request.customerId(), request.currency());
        request.items().forEach(i ->
                order.addItem(i.productId(), i.productName(), i.quantity(), i.unitPrice()));
        return mapper.toResponse(repository.save(order));
    }

    @Transactional(readOnly = true)
    public OrderResponse get(UUID id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> listByCustomer(UUID customerId) {
        return repository.findByCustomerId(customerId).stream()
                .map(mapper::toResponse)
                .toList();
    }
}