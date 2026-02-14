package com.notifyhub.observer;

/**
 * NotificationEvent
 * Observer Pattern - Event object that is passed to observers
 */
public class NotificationEvent {
    private String title;
    private String message;
    private String type;
    private long timestamp;

    public NotificationEvent(String title, String message, String type) {
        this.title = title;
        this.message = message;
        this.type = type;
        this.timestamp = System.currentTimeMillis();
    }

    public String getTitle() { return title; }
    public String getMessage() { return message; }
    public String getType() { return type; }
    public long getTimestamp() { return timestamp; }
}

