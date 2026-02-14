package com.notifyhub.observer;

/**
 * Subject Interface
 * Observer Pattern - defines the interface for notification subjects
 */
public interface Subject {
    void attach(Observer observer);
    void detach(Observer observer);
    void notifyAllObservers(NotificationEvent event);
}

