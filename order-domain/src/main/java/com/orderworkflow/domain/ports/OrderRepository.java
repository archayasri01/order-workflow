
package com.orderworkflow.domain.ports;

import com.orderworkflow.domain.Order;
import java.util.Optional;

public interface OrderRepository {

    void save(Order order);

    Optional<Order> findById(String orderId);
}
