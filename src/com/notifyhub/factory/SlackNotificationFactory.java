package com.notifyhub.factory;

/**
 * SlackNotificationFactory
 * Factory for creating SlackNotification instances
 */
public class SlackNotificationFactory implements NotificationFactory {
    @Override
    public Notification createNotification(String title, String message, String recipient) {
        return new SlackNotification(title, message, recipient);
    }

    @Override
    public String getType() {
        return "SLACK";
    }
}

