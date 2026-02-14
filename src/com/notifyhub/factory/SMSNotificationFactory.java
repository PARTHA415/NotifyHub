package com.notifyhub.factory;

/**
 * SMSNotificationFactory
 * Factory for creating SMSNotification instances
 */
public class SMSNotificationFactory implements NotificationFactory {
    @Override
    public Notification createNotification(String title, String message, String recipient) {
        return new SMSNotification(title, message, recipient);
    }

    @Override
    public String getType() {
        return "SMS";
    }
}

