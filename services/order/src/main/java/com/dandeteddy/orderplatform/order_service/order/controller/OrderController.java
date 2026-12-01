package com.dandeteddy.orderplatform.order_service.order.controller;

import com.dandeteddy.orderplatform.order_service.order.dto.CreateOrderRequest;
import com.dandeteddy.orderplatform.order_service.order.dto.OrderResponse;
import com.dandeteddy.orderplatform.order_service.order.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> create(@Valid @RequestBody CreateOrderRequest request) {
        OrderResponse created = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping("/{id}")
    public OrderResponse get(@PathVariable UUID id) {
        return service.get(id);
    }

    @GetMapping
    public List<OrderResponse> listByCustomer(@RequestParam UUID customerId) {
        return service.listByCustomer(customerId);
    }
}