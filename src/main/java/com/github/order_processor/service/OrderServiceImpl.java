package com.github.order_processor.service;

import com.github.order_processor.model.Item;
import com.github.order_processor.model.Order;

import java.util.List;

public class OrderServiceImpl implements OrderService {
    @Override
    public Order createOrder(List<Item> items) {
        if (items == null) {
            throw new IllegalArgumentException("items is null");
        } else if (items.isEmpty()) {
            throw new IllegalArgumentException("items is empty");
        }
        return new Order(items);
    }
}
