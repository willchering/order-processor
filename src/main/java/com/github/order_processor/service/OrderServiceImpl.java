package com.github.order_processor.service;

import com.github.order_processor.model.Order;

public class OrderServiceImpl implements OrderService {
    @Override
    public Order createOrder() {
        return new Order();
    }
}
