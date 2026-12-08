package com.orderworkflow.domain.events;

public class OrderCancelled {

    private final String orderId;

    public OrderCancelled(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderId() {
        return orderId;
    }
}