package com.notifyhub.strategy;

/**
 * NotificationStrategy Interface
 * Strategy Pattern - defines the interface for notification strategies
 */
public interface NotificationStrategy {
    void send(String title, String message, String recipient);
    String getType();
}

