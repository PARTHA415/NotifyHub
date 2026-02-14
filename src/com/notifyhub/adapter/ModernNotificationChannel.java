package com.notifyhub.adapter;

/**
 * ModernNotificationChannel Interface
 * Adapter Pattern - Modern notification channel interface (target interface)
 */
public interface ModernNotificationChannel {
    void send(String title, String message, String recipient);
    String getChannelName();
}

