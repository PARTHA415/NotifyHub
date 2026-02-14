package com.notifyhub.observer;

/**
 * Observer Interface
 * Observer Pattern - defines the interface for notification observers
 */
public interface Observer {
    void update(NotificationEvent event);
    String getObserverName();
}

