package com.notifyhub.decorator;

/**
 * EncryptionDecorator
 * Decorator Pattern - Adds encryption capability to notifications
 */
public class EncryptionDecorator extends NotificationDecorator {
    public EncryptionDecorator(NotificationComponent notification) {
        super(notification);
    }

    @Override
    public void send() {
        super.send();
        System.out.println("  [DECORATOR] Encrypting message...");
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Encryption";
    }
}

