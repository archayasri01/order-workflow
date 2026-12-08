package com.orderworkflow;
import com.orderworkflow.domain.events.OrderCancelled;
import com.orderworkflow.domain.events.PaymentRecorded;
import com.orderworkflow.domain.events.OrderConfirmed;
import com.orderworkflow.domain.Order;
import com.orderworkflow.domain.OrderStatus;
import com.orderworkflow.domain.OrderLine;
import com.orderworkflow.application.OrderApplicationService;
import com.orderworkflow.adapters.repository.InMemoryOrderRepository;
import com.orderworkflow.adapters.notification.ConsoleNotificationAdapter;
import com.orderworkflow.adapters.time.SystemTimeAdapter;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class OrderApplicationServiceTest {

    @Test
    void shouldCreateOrder() {

        InMemoryOrderRepository repository =
                new InMemoryOrderRepository();

        OrderApplicationService service =
                new OrderApplicationService(
                        repository,
                        new ConsoleNotificationAdapter(),
                        new SystemTimeAdapter()
                );

        service.createOrder("ORD101");

        Order order = repository.findById("ORD101")
                .orElseThrow();

        assertEquals("ORD101", order.getOrderId());
        assertEquals(OrderStatus.DRAFT, order.getStatus());
    }

    @Test
    void shouldConfirmOrder() {

        InMemoryOrderRepository repository =
                new InMemoryOrderRepository();

        Order order = new Order("ORD102");

        order.addLine(
                new OrderLine(
                        "Laptop",
                        new BigDecimal("50000"),
                        1
                )
        );

        repository.save(order);

        OrderApplicationService service =
                new OrderApplicationService(
                        repository,
                        new ConsoleNotificationAdapter(),
                        new SystemTimeAdapter()
                );

        service.confirmOrder("ORD102", "customer@gmail.com");

        Order confirmedOrder = repository.findById("ORD102")
                .orElseThrow();

        assertEquals(
                OrderStatus.CONFIRMED,
                confirmedOrder.getStatus()
        );
    }

    @Test
    void shouldRecordPayment() {

        InMemoryOrderRepository repository =
                new InMemoryOrderRepository();

        Order order = new Order("ORD103");

        order.addLine(
                new OrderLine(
                        "Mobile",
                        new BigDecimal("20000"),
                        1
                )
        );

        order.confirm();

        repository.save(order);

        OrderApplicationService service =
                new OrderApplicationService(
                        repository,
                        new ConsoleNotificationAdapter(),
                        new SystemTimeAdapter()
                );

        service.recordPayment("ORD103", "customer@gmail.com");

        Order paidOrder = repository.findById("ORD103")
                .orElseThrow();

        assertEquals(
                OrderStatus.PAID,
                paidOrder.getStatus()
        );
    }

    @Test
    void shouldCancelOrder() {

        InMemoryOrderRepository repository =
                new InMemoryOrderRepository();

        Order order = new Order("ORD104");

        order.addLine(
                new OrderLine(
                        "Keyboard",
                        new BigDecimal("1500"),
                        1
                )
        );

        repository.save(order);

        OrderApplicationService service =
                new OrderApplicationService(
                        repository,
                        new ConsoleNotificationAdapter(),
                        new SystemTimeAdapter()
                );

        service.cancelOrder("ORD104", "customer@gmail.com");

        Order cancelledOrder = repository.findById("ORD104")
                .orElseThrow();

        assertEquals(
                OrderStatus.CANCELLED,
                cancelledOrder.getStatus()
        );
    }

    @Test
    void shouldNotCancelPaidOrder() {

        Order order = new Order("ORD105");

        order.addLine(
                new OrderLine(
                        "Laptop",
                        new BigDecimal("50000"),
                        1
                )
        );

        order.confirm();
        order.recordPayment();

        assertThrows(
                IllegalStateException.class,
                order::cancel
        );
    }

    @Test
    void shouldNotConfirmEmptyOrder() {

        Order order = new Order("ORD106");

        assertThrows(
                IllegalStateException.class,
                order::confirm
        );
    }

    @Test
    void shouldGenerateOrderConfirmedEvent() {

        Order order = new Order("ORD107");

        order.addLine(
                new OrderLine(
                        "Laptop",
                        new BigDecimal("50000"),
                        1
                )
        );

        order.confirm();

        assertEquals(1, order.getDomainEvents().size());

        assertTrue(
                order.getDomainEvents().get(0)
                        instanceof OrderConfirmed
        );
    }

    @Test
    void shouldGeneratePaymentRecordedEvent() {

        Order order = new Order("ORD108");

        order.addLine(
                new OrderLine(
                        "Laptop",
                        new BigDecimal("50000"),
                        1
                )
        );

        order.confirm();
        order.recordPayment();

        assertEquals(2, order.getDomainEvents().size());

        assertTrue(
                order.getDomainEvents().get(1)
                        instanceof PaymentRecorded
        );
    }

    @Test
    void shouldGenerateOrderCancelledEvent() {

        Order order = new Order("ORD109");

        order.addLine(
                new OrderLine(
                        "Keyboard",
                        new BigDecimal("1500"),
                        1
                )
        );

        order.cancel();

        assertEquals(1, order.getDomainEvents().size());

        assertTrue(
                order.getDomainEvents().get(0)
                        instanceof OrderCancelled
        );
    }

}
