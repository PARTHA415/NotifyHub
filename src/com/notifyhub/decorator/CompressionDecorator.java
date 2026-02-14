package com.notifyhub.decorator;

/**
 * CompressionDecorator
 * Decorator Pattern - Adds compression capability to notifications
 */
public class CompressionDecorator extends NotificationDecorator {
    public CompressionDecorator(NotificationComponent notification) {
        super(notification);
    }

    @Override
    public void send() {
        System.out.println("  [DECORATOR] Compressing message...");
        super.send();
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Compression";
    }
}

