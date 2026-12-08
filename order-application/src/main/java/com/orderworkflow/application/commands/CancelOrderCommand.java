
package com.orderworkflow.application.commands;

public class CancelOrderCommand {

    private final String orderId;
    private final String recipient;

    public CancelOrderCommand(String orderId, String recipient) {
        this.orderId = orderId;
        this.recipient = recipient;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getRecipient() {
        return recipient;
    }
}

