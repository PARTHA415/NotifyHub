package com.notifyhub.observer;

import java.util.*;

/**
 * LogObserver
 * Observer Pattern - Logging observer implementation
 */
public class LogObserver implements Observer {
    @Override
    public void update(NotificationEvent event) {
        System.out.println("  [LOG OBSERVER] " + getObserverName());
        System.out.println("    Event: " + event.getTitle());
        System.out.println("    Type: " + event.getType());
        System.out.println("    Time: " + new Date(event.getTimestamp()));
    }

    @Override
    public String getObserverName() {
        return "LogObserver";
    }
}

