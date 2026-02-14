package com.notifyhub.strategy;

/**
 * NotificationContext
 * Strategy Pattern - Context that uses a NotificationStrategy
 */
public class NotificationContext {
    private NotificationStrategy strategy;

    public NotificationContext(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    public void sendNotification(String title, String message, String recipient) {
        strategy.send(title, message, recipient);
    }

    public String getStrategyType() {
        return strategy.getType();
    }
}

