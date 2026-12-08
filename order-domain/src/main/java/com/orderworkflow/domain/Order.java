
package com.orderworkflow.domain;

import com.orderworkflow.domain.events.OrderConfirmed;
import com.orderworkflow.domain.events.PaymentRecorded;
import com.orderworkflow.domain.events.OrderCancelled;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private final String orderId;
    private OrderStatus status;
    private final List<OrderLine> orderLines;
    private final List<Object> domainEvents;

    public Order(String orderId) {

        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("Order ID cannot be empty");
        }

        this.orderId = orderId;
        this.status = OrderStatus.DRAFT;
        this.orderLines = new ArrayList<>();
        this.domainEvents = new ArrayList<>();
    }

    public void addLine(OrderLine line) {

        if (status != OrderStatus.DRAFT) {
            throw new IllegalStateException("Cannot add items");
        }

        if (line == null) {
            throw new IllegalArgumentException("Order line cannot be null");
        }

        orderLines.add(line);
    }

    public void confirm() {

        if (orderLines.isEmpty()) {
            throw new IllegalStateException("Order must contain items");
        }

        if (status != OrderStatus.DRAFT) {
            throw new IllegalStateException("Invalid order status");
        }

        status = OrderStatus.CONFIRMED;
        domainEvents.add(new OrderConfirmed(orderId));
    }

    public void recordPayment() {

        if (status != OrderStatus.CONFIRMED) {
            throw new IllegalStateException(
                    "Order must be confirmed first"
            );
        }

        status = OrderStatus.PAID;

        domainEvents.add(
                new PaymentRecorded(orderId, getTotal())
        );
    }

    public void cancel() {

        if (status == OrderStatus.PAID ||
                status == OrderStatus.CANCELLED) {
            throw new IllegalStateException("Cannot cancel this order");
        }

        status = OrderStatus.CANCELLED;
        domainEvents.add(new OrderCancelled(orderId));
    }

    public BigDecimal getTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for (OrderLine line : orderLines) {
            total = total.add(line.getTotal());
        }

        return total;
    }

    public String getOrderId() {
        return orderId;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<OrderLine> getOrderLines() {
        return List.copyOf(orderLines);
    }

    public List<Object> getDomainEvents() {
        return List.copyOf(domainEvents);
    }
}
