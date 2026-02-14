package com.notifyhub.factory;

/**
 * SMSNotification
 * Concrete implementation of Notification for SMS delivery
 */
public class SMSNotification implements Notification {
    private String title;
    private String message;
    private String recipient;

    public SMSNotification(String title, String message, String recipient) {
        this.title = title;
        this.message = message;
        this.recipient = recipient;
    }

    @Override
    public void send() {
        System.out.println("[SMS] Sending to: " + recipient);
        System.out.println("  Text: " + message);
    }

    @Override
    public String getType() {
        return "SMS";
    }
}

