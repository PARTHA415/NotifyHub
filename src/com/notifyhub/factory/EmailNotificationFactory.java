package com.notifyhub.factory;

/**
 * EmailNotificationFactory
 * Factory for creating EmailNotification instances
 */
public class EmailNotificationFactory implements NotificationFactory {
    @Override
    public Notification createNotification(String title, String message, String recipient) {
        return new EmailNotification(title, message, recipient);
    }

    @Override
    public String getType() {
        return "EMAIL";
    }
}

