
package com.orderworkflow.application;

import com.orderworkflow.domain.Order;
import com.orderworkflow.domain.ports.OrderRepository;
import com.orderworkflow.domain.ports.NotificationPort;
import com.orderworkflow.domain.ports.TimeProvider;

import com.orderworkflow.application.commands.CreateOrderCommand;
import com.orderworkflow.application.commands.ConfirmOrderCommand;
import com.orderworkflow.application.commands.RecordPaymentCommand;
import com.orderworkflow.application.commands.CancelOrderCommand;

public class OrderApplicationService {

    private final OrderRepository repository;
    private final NotificationPort notification;
    private final TimeProvider timeProvider;

    public OrderApplicationService(
            OrderRepository repository,
            NotificationPort notification,
            TimeProvider timeProvider) {

        this.repository = repository;
        this.notification = notification;
        this.timeProvider = timeProvider;
    }

    public void createOrder(String orderId) {
        createOrder(new CreateOrderCommand(orderId));
    }

    public void createOrder(CreateOrderCommand command) {

        Order order = new Order(command.getOrderId());

        repository.save(order);
    }

    public void confirmOrder(String orderId, String recipient) {
        confirmOrder(new ConfirmOrderCommand(orderId, recipient));
    }

    public void confirmOrder(ConfirmOrderCommand command) {

        Order order = repository.findById(command.getOrderId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Order not found"));

        order.confirm();

        repository.save(order);

        notification.send(
                command.getRecipient(),
                "Your order has been confirmed at " + timeProvider.now()
        );
    }

    public void recordPayment(String orderId, String recipient) {
        recordPayment(new RecordPaymentCommand(orderId, recipient));
    }

    public void recordPayment(RecordPaymentCommand command) {

        Order order = repository.findById(command.getOrderId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Order not found"));

        order.recordPayment();

        repository.save(order);

        notification.send(
                command.getRecipient(),
                "Your payment has been recorded"
        );
    }

    public void cancelOrder(String orderId, String recipient) {
        cancelOrder(new CancelOrderCommand(orderId, recipient));
    }

    public void cancelOrder(CancelOrderCommand command) {

        Order order = repository.findById(command.getOrderId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Order not found"));

        order.cancel();

        repository.save(order);

        notification.send(
                command.getRecipient(),
                "Your order has been cancelled"
        );
    }
}
