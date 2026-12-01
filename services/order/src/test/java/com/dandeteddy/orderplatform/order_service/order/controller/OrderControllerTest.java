package com.dandeteddy.orderplatform.order_service.order.controller;

import com.dandeteddy.orderplatform.order_service.order.dto.OrderResponse;
import com.dandeteddy.orderplatform.order_service.order.entity.OrderStatus;
import com.dandeteddy.orderplatform.order_service.order.exception.OrderNotFoundException;
import com.dandeteddy.orderplatform.order_service.order.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired MockMvc mockMvc;
    @MockitoBean OrderService service;

    private static final String VALID_BODY = """
            {"customerId":"11111111-1111-1111-1111-111111111111","currency":"USD",
             "items":[{"productId":"22222222-2222-2222-2222-222222222222",
                       "productName":"Keyboard","quantity":2,"unitPrice":49.99}]}
            """;

    @Test
    void createReturns201WithLocation() throws Exception {
        UUID id = UUID.randomUUID();
        given(service.create(any())).willReturn(new OrderResponse(
                id, UUID.randomUUID(), OrderStatus.CREATED, "USD",
                new BigDecimal("99.98"), Instant.now(), List.of()));

        mockMvc.perform(post("/orders").contentType(MediaType.APPLICATION_JSON).content(VALID_BODY))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.status").value("CREATED"));
    }

    @Test
    void getUnknownOrderReturns404() throws Exception {
        UUID id = UUID.randomUUID();
        given(service.get(id)).willThrow(new OrderNotFoundException(id));

        mockMvc.perform(get("/orders/{id}", id))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Order not found"));
    }

    @Test
    void createWithInvalidBodyReturns400() throws Exception {
        String invalid = """
                {"customerId":"11111111-1111-1111-1111-111111111111","currency":"usd","items":[]}
                """;

        mockMvc.perform(post("/orders").contentType(MediaType.APPLICATION_JSON).content(invalid))
                .andExpect(status().isBadRequest());
    }
}