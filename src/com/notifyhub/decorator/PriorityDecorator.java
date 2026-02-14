package com.notifyhub.decorator;

/**
 * PriorityDecorator
 * Decorator Pattern - Adds priority capability to notifications
 */
public class PriorityDecorator extends NotificationDecorator {
    private String priority;

    public PriorityDecorator(NotificationComponent notification, String priority) {
        super(notification);
        this.priority = priority;
    }

    @Override
    public void send() {
        System.out.println("  [DECORATOR] Setting priority: " + priority);
        super.send();
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Priority(" + priority + ")";
    }
}

