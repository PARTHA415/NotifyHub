package com.notifyhub.factory;

/**
 * SlackNotification
 * Concrete implementation of Notification for Slack delivery
 */
public class SlackNotification implements Notification {
    private String title;
    private String message;
    private String recipient;

    public SlackNotification(String title, String message, String recipient) {
        this.title = title;
        this.message = message;
        this.recipient = recipient;
    }

    @Override
    public void send() {
        System.out.println("[SLACK] Sending to: " + recipient);
        System.out.println("  Title: " + title);
        System.out.println("  Message: " + message);
    }

    @Override
    public String getType() {
        return "SLACK";
    }
}

