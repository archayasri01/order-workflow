
package com.orderworkflow.domain.ports;

public interface NotificationPort {

    void send(String recipient, String message);
}
