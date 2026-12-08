package com.orderworkflow.domain.events;

import java.math.BigDecimal;

public class PaymentRecorded {

    private final String orderId;
    private final BigDecimal amount;

    public PaymentRecorded(String orderId, BigDecimal amount) {
        this.orderId = orderId;
        this.amount = amount;
    }

    public String getOrderId() {
        return orderId;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}