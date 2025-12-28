package com.github.order_processor.model;

import java.util.List;

public class Order {

    public Order (List<Item> items) {
        this.items = items;
    }

    List<Item> items;

    public List<Item> getItems() {
        return items;
    }
}
