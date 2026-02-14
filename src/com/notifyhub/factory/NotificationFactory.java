package com.notifyhub.factory;

/**
 * NotificationFactory Interface
 * Abstract Factory for creating notifications
 */
public interface NotificationFactory {
    Notification createNotification(String title, String message, String recipient);
    String getType();
}

