
package com.orderworkflow.adapters.notification;

import com.orderworkflow.domain.ports.NotificationPort;

public class ConsoleNotificationAdapter implements NotificationPort {

    @Override
    public void send(String recipient, String message) {

        System.out.println("To: " + recipient);

        System.out.println("Message: " + message);
    }
}
