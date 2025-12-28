package com.github.order_processor.service;

import com.github.order_processor.model.Item;
import com.github.order_processor.model.Order;

import java.util.List;

public class OrderServiceImpl implements OrderService {
    @Override
    public Order createOrder(List<Item> items) {
        return new Order(items);
    }
}
