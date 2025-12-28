package com.github.order_processor.service;

import com.github.order_processor.model.Item;
import com.github.order_processor.model.Order;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.internal.matchers.Or;

import java.util.Collections;
import java.util.List;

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
        Order actual = orderService.createOrder(Collections.emptyList());

        assertNotNull(actual);
    }

    @Test
    public void orderWithAnItemGetsCreated() {
        Order order = orderService.createOrder(List.of(new Item()));
        List<Item> actual = order.getItems();

        assertNotNull(actual);
        assertFalse(actual.isEmpty());
    }

    @Test
    public void orderWithItemsGetsCreated() {
        List<Item> expected = List.of(new Item(), new Item());
        Order order = orderService.createOrder(List.of(new Item()));
        List<Item> actual = order.getItems();

        assertNotNull(actual);
        assertFalse(actual.isEmpty());
        assertEquals(expected, actual);
    }

}