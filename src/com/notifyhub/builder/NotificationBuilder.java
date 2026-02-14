package com.notifyhub.builder;

import java.util.*;

/**
 * NotificationBuilder
 * Builder Pattern - Fluent builder for constructing notifications
 */
public class NotificationBuilder {
    private String title;
    private String message;
    private String recipient;
    private String type;
    private List<String> channels;
    private String priority;
    private int retryCount;
    private boolean encrypt;
    private boolean log;

    public NotificationBuilder() {
        this.channels = new ArrayList<>();
        this.retryCount = 1;
        this.encrypt = false;
        this.log = false;
    }

    public NotificationBuilder title(String title) {
        this.title = title;
        return this;
    }

    public NotificationBuilder message(String message) {
        this.message = message;
        return this;
    }

    public NotificationBuilder recipient(String recipient) {
        this.recipient = recipient;
        return this;
    }

    public NotificationBuilder type(String type) {
        this.type = type;
        return this;
    }

    public NotificationBuilder addChannel(String channel) {
        this.channels.add(channel);
        return this;
    }

    public NotificationBuilder priority(String priority) {
        this.priority = priority;
        return this;
    }

    public NotificationBuilder retryCount(int count) {
        this.retryCount = count;
        return this;
    }

    public NotificationBuilder withEncryption(boolean encrypt) {
        this.encrypt = encrypt;
        return this;
    }

    public NotificationBuilder withLogging(boolean log) {
        this.log = log;
        return this;
    }

    public BuiltNotification build() {
        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("Title is required");
        }
        if (message == null || message.isEmpty()) {
            throw new IllegalArgumentException("Message is required");
        }
        if (recipient == null || recipient.isEmpty()) {
            throw new IllegalArgumentException("Recipient is required");
        }
        return new BuiltNotification(this);
    }

    // Getters for BuiltNotification
    public String getTitle() { return title; }
    public String getMessage() { return message; }
    public String getRecipient() { return recipient; }
    public String getType() { return type; }
    public List<String> getChannels() { return channels; }
    public String getPriority() { return priority; }
    public int getRetryCount() { return retryCount; }
    public boolean isEncrypt() { return encrypt; }
    public boolean isLog() { return log; }
}

