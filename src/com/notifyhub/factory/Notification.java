package com.notifyhub.factory;

/**
 * Notification Interface
 * Base interface for all notification types in the Factory Pattern
 */
public interface Notification {
    void send();
    String getType();
}

