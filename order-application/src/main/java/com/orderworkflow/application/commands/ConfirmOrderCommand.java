
package com.orderworkflow.application.commands;

public class ConfirmOrderCommand {

    private final String orderId;
    private final String recipient;

    public ConfirmOrderCommand(String orderId, String recipient) {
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

