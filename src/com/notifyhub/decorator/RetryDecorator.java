package com.notifyhub.decorator;

/**
 * RetryDecorator
 * Decorator Pattern - Adds retry capability to notifications
 */
public class RetryDecorator extends NotificationDecorator {
    private int maxRetries;

    public RetryDecorator(NotificationComponent notification, int maxRetries) {
        super(notification);
        this.maxRetries = maxRetries;
    }

    @Override
    public void send() {
        for (int i = 1; i <= maxRetries; i++) {
            try {
                super.send();
                System.out.println("  [DECORATOR] Retry attempt " + i + " succeeded");
                break;
            } catch (Exception e) {
                System.out.println("  [DECORATOR] Retry attempt " + i + " failed");
                if (i == maxRetries) {
                    throw new RuntimeException("Failed after " + maxRetries + " retries");
                }
            }
        }
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Retry(" + maxRetries + ")";
    }
}

