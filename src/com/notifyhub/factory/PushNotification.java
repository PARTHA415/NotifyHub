package com.notifyhub.factory;

/**
 * PushNotification
 * Concrete implementation of Notification for push notification delivery
 */
public class PushNotification implements Notification {
    private String title;
    private String message;
    private String recipient;

    public PushNotification(String title, String message, String recipient) {
        this.title = title;
        this.message = message;
        this.recipient = recipient;
    }

    @Override
    public void send() {
        System.out.println("[PUSH] Sending to device: " + recipient);
        System.out.println("  Title: " + title);
        System.out.println("  Message: " + message);
    }

    @Override
    public String getType() {
        return "PUSH";
    }
}

