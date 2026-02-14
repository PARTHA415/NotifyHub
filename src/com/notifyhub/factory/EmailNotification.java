package com.notifyhub.factory;

/**
 * EmailNotification
 * Concrete implementation of Notification for email delivery
 */
public class EmailNotification implements Notification {
    private String title;
    private String message;
    private String recipient;

    public EmailNotification(String title, String message, String recipient) {
        this.title = title;
        this.message = message;
        this.recipient = recipient;
    }

    @Override
    public void send() {
        System.out.println("[EMAIL] Sending to: " + recipient);
        System.out.println("  Subject: " + title);
        System.out.println("  Body: " + message);
    }

    @Override
    public String getType() {
        return "EMAIL";
    }
}

