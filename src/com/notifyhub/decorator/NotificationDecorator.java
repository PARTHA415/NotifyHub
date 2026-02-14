package com.notifyhub.decorator;

/**
 * NotificationDecorator
 * Decorator Pattern - Abstract decorator class
 */
public abstract class NotificationDecorator implements NotificationComponent {
    protected NotificationComponent notification;

    public NotificationDecorator(NotificationComponent notification) {
        this.notification = notification;
    }

    @Override
    public void send() {
        notification.send();
    }

    @Override
    public String getDescription() {
        return notification.getDescription();
    }
}

