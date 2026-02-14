package com.notifyhub.decorator;

/**
 * BaseNotification
 * Decorator Pattern - Abstract base class for notifications
 */
public abstract class BaseNotification implements NotificationComponent {
    protected String title;
    protected String message;
    protected String recipient;

    public BaseNotification(String title, String message, String recipient) {
        this.title = title;
        this.message = message;
        this.recipient = recipient;
    }

    @Override
    public String getDescription() {
        return "Notification to: " + recipient;
    }
}

