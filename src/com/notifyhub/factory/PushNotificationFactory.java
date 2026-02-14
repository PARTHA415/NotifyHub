package com.notifyhub.factory;

/**
 * PushNotificationFactory
 * Factory for creating PushNotification instances
 */
public class PushNotificationFactory implements NotificationFactory {
    @Override
    public Notification createNotification(String title, String message, String recipient) {
        return new PushNotification(title, message, recipient);
    }

    @Override
    public String getType() {
        return "PUSH";
    }
}

