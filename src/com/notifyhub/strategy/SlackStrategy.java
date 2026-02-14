package com.notifyhub.strategy;

/**
 * SlackStrategy
 * Strategy Pattern - Slack notification strategy implementation
 */
public class SlackStrategy implements NotificationStrategy {
    @Override
    public void send(String title, String message, String recipient) {
        System.out.println("[SLACK STRATEGY] Sending to: " + recipient);
        System.out.println("  Title: " + title);
        System.out.println("  Message: " + message);
        System.out.println("  Status: Sent ✓\n");
    }

    @Override
    public String getType() {
        return "SLACK";
    }
}

