package com.notifyhub.strategy;

/**
 * SMSStrategy
 * Strategy Pattern - SMS notification strategy implementation
 */
public class SMSStrategy implements NotificationStrategy {
    @Override
    public void send(String title, String message, String recipient) {
        System.out.println("[SMS STRATEGY] Sending SMS to: " + recipient);
        System.out.println("  Title: " + title);
        System.out.println("  Text: " + message);
        System.out.println("  Status: Sent ✓\n");
    }

    @Override
    public String getType() {
        return "SMS";
    }
}

