package com.notifyhub.strategy;

/**
 * EmailStrategy
 * Strategy Pattern - Email notification strategy implementation
 */
public class EmailStrategy implements NotificationStrategy {
    @Override
    public void send(String title, String message, String recipient) {
        System.out.println("[EMAIL STRATEGY] Sending email to: " + recipient);
        System.out.println("  Subject: " + title);
        System.out.println("  Body: " + message);
        System.out.println("  Status: Sent ✓\n");
    }

    @Override
    public String getType() {
        return "EMAIL";
    }
}

