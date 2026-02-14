package com.notifyhub.decorator;

/**
 * NotificationComponent Interface
 * Decorator Pattern - defines the interface for notification components
 */
public interface NotificationComponent {
    void send();
    String getDescription();
}

