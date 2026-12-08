package com.orderworkflow.domain.events;

public class OrderConfirmed {

    private final String orderId;

    public OrderConfirmed(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderId() {
        return orderId;
    }
}