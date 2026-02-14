package com.notifyhub.builder;

import java.util.*;

/**
 * BuiltNotification
 * Builder Pattern - The notification object created by the builder
 */
public class BuiltNotification {
    private String title;
    private String message;
    private String recipient;
    private String type;
    private List<String> channels;
    private String priority;
    private int retryCount;
    private boolean encrypt;
    private boolean log;

    public BuiltNotification(NotificationBuilder builder) {
        this.title = builder.getTitle();
        this.message = builder.getMessage();
        this.recipient = builder.getRecipient();
        this.type = builder.getType();
        this.channels = new ArrayList<>(builder.getChannels());
        this.priority = builder.getPriority();
        this.retryCount = builder.getRetryCount();
        this.encrypt = builder.isEncrypt();
        this.log = builder.isLog();
    }

    public void send() {
        System.out.println("==========================================");
        System.out.println("[BUILT NOTIFICATION]");
        System.out.println("  Title: " + title);
        System.out.println("  Message: " + message);
        System.out.println("  Recipient: " + recipient);
        if (type != null) {
            System.out.println("  Type: " + type);
        }
        if (priority != null) {
            System.out.println("  Priority: " + priority);
        }
        System.out.println("  Channels: " + channels);
        System.out.println("  Retry Count: " + retryCount);
        System.out.println("  Encryption: " + (encrypt ? "Enabled" : "Disabled"));
        System.out.println("  Logging: " + (log ? "Enabled" : "Disabled"));

        if (log) {
            System.out.println("  [LOG] Notification logged at: " + new Date());
        }

        if (encrypt) {
            System.out.println("  [ENCRYPT] Message encrypted");
        }

        System.out.println("  Status: Sent!");
        System.out.println("==========================================\n");
    }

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

