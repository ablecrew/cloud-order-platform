package com.dandeteddy.orderplatform.order_service.order.repository;

import com.dandeteddy.orderplatform.order_service.order.entity.Order;
import com.dandeteddy.orderplatform.order_service.order.entity.OrderStatus;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;
import com.dandeteddy.orderplatform.order_service.TestcontainersConfiguration;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
@Transactional
class OrderRepositoryTest {

    @Autowired OrderRepository repository;
    @Autowired EntityManager em;

    @Test
    void savesAndReloadsOrderWithItems() {
        Order order = Order.create(UUID.randomUUID(), "USD");
        order.addItem(UUID.randomUUID(), "Keyboard", 2, new BigDecimal("49.99"));
        order.addItem(UUID.randomUUID(), "Mouse", 1, new BigDecimal("19.50"));

        repository.saveAndFlush(order);
        em.clear(); // force a real read from the database

        Order loaded = repository.findById(order.getId()).orElseThrow();

        assertThat(loaded.getStatus()).isEqualTo(OrderStatus.CREATED);
        assertThat(loaded.getTotalAmount()).isEqualByComparingTo("119.48");
        assertThat(loaded.getItems()).hasSize(2);
        assertThat(loaded.getVersion()).isNotNull();
    }
}