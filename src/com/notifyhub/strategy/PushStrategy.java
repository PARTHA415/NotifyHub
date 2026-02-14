package com.notifyhub.strategy;

/**
 * PushStrategy
 * Strategy Pattern - Push notification strategy implementation
 */
public class PushStrategy implements NotificationStrategy {
    @Override
    public void send(String title, String message, String recipient) {
        System.out.println("[PUSH STRATEGY] Sending push to device: " + recipient);
        System.out.println("  Title: " + title);
        System.out.println("  Message: " + message);
        System.out.println("  Status: Sent ✓\n");
    }

    @Override
    public String getType() {
        return "PUSH";
    }
}

