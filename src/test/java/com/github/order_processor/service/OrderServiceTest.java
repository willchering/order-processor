package com.github.order_processor.service;

import com.github.order_processor.model.Item;
import com.github.order_processor.model.Order;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
    public void orderWithItemsGetsCreated() {
        List<Item> expected = List.of(new Item(), new Item());
        Order order = orderService.createOrder(expected);
        List<Item> actual = order.getItems();

        assertNotNull(actual);
        assertFalse(actual.isEmpty());
        assertEquals(expected, actual);
    }

    @Test
    public void orderWithNoItemsThrowsIllegalArgumentException() {
        RuntimeException re = assertThrows(IllegalArgumentException.class, () -> orderService.createOrder(Collections.emptyList()));
        assertEquals("items is empty", re.getMessage());
    }

    @Test
    public void orderWithNullItemsThrowsIllegalArgumentException() {
        RuntimeException re = assertThrows(IllegalArgumentException.class, () -> orderService.createOrder(Collections.emptyList()));
        assertEquals("items is null", re.getMessage());
    }

}