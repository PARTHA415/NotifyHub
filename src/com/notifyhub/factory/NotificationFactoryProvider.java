package com.notifyhub.factory;

import java.util.*;

/**
 * NotificationFactoryProvider
 * Provides factory methods to create notifications based on type
 */
public class NotificationFactoryProvider {
    private static final Map<NotificationType, NotificationFactory> factories = new HashMap<>();

    static {
        factories.put(NotificationType.EMAIL, new EmailNotificationFactory());
        factories.put(NotificationType.SMS, new SMSNotificationFactory());
        factories.put(NotificationType.PUSH, new PushNotificationFactory());
        factories.put(NotificationType.SLACK, new SlackNotificationFactory());
    }

    public static Notification createNotification(NotificationType type, String title,
                                                   String message, String recipient) {
        NotificationFactory factory = factories.get(type);
        if (factory == null) {
            throw new IllegalArgumentException("Unknown notification type: " + type);
        }
        return factory.createNotification(title, message, recipient);
    }

    public static NotificationFactory getFactory(NotificationType type) {
        return factories.get(type);
    }
}

