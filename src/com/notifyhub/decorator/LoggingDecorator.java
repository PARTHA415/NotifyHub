package com.notifyhub.decorator;

import java.util.*;

/**
 * LoggingDecorator
 * Decorator Pattern - Adds logging capability to notifications
 */
public class LoggingDecorator extends NotificationDecorator {
    public LoggingDecorator(NotificationComponent notification) {
        super(notification);
    }

    @Override
    public void send() {
        System.out.println("  [DECORATOR] Logging notification...");
        super.send();
        System.out.println("  [DECORATOR] Logged at: " + new Date());
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Logging";
    }
}

