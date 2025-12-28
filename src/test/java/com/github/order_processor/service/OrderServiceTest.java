package com.github.order_processor.service;

import com.github.order_processor.model.Order;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.internal.matchers.Or;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    OrderService orderService;

    @BeforeEach
    public void setUp() {
        orderService = new OrderServiceImpl();
    }

    @AfterEach
    public void tearDown() {

    }

    @Test
    public void orderWithNoItemsGetsCreated() {
        Order actual = orderService.createOrder();

        assertNotNull(actual);
    }

}