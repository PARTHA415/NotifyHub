package com.notifyhub.decorator;

/**
 * SimpleNotification
 * Decorator Pattern - Concrete base notification implementation
 */
public class SimpleNotification extends BaseNotification {
    public SimpleNotification(String title, String message, String recipient) {
        super(title, message, recipient);
    }

    @Override
    public void send() {
        System.out.println("[NOTIFICATION] Sending to: " + recipient);
        System.out.println("  Title: " + title);
        System.out.println("  Message: " + message);
    }
}

