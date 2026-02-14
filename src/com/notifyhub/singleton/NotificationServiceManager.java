package com.notifyhub.singleton;

import java.util.*;

/**
 * NotificationServiceManager
 * Singleton Pattern - Ensures only one instance of notification service exists
 */
public class NotificationServiceManager {
    private static NotificationServiceManager instance;
    private List<String> sentNotifications;
    private int totalNotifications;
    private Date startTime;

    private NotificationServiceManager() {
        this.sentNotifications = new ArrayList<>();
        this.totalNotifications = 0;
        this.startTime = new Date();
    }

    public static synchronized NotificationServiceManager getInstance() {
        if (instance == null) {
            instance = new NotificationServiceManager();
            System.out.println("[SINGLETON] NotificationServiceManager instance created");
        }
        return instance;
    }

    public void sendNotification(String title, String message, String recipient) {
        totalNotifications++;
        String notification = "[#" + totalNotifications + "] " + title + " -> " + recipient;
        sentNotifications.add(notification);

        System.out.println("[SINGLETON SERVICE] Sending notification #" + totalNotifications);
        System.out.println("  Title: " + title);
        System.out.println("  Message: " + message);
        System.out.println("  Recipient: " + recipient);
        System.out.println("  Status: Sent!\n");
    }

    public List<String> getSentNotifications() {
        return new ArrayList<>(sentNotifications);
    }

    public int getTotalNotificationsSent() {
        return totalNotifications;
    }

    public long getUptime() {
        return new Date().getTime() - startTime.getTime();
    }

    public void printStatistics() {
        System.out.println("\n========================================");
        System.out.println("NOTIFICATION SERVICE STATISTICS");
        System.out.println("========================================");
        System.out.println("Total notifications sent: " + totalNotifications);
        System.out.println("Service uptime: " + getUptime() + " ms");
        System.out.println("Started at: " + startTime);
        System.out.println("\nNotification History:");

        if (sentNotifications.isEmpty()) {
            System.out.println("  (No notifications sent yet)");
        } else {
            for (String notification : sentNotifications) {
                System.out.println("  - " + notification);
            }
        }
        System.out.println();
    }

    public void clearHistory() {
        sentNotifications.clear();
        totalNotifications = 0;
        System.out.println("[SINGLETON SERVICE] History cleared\n");
    }
}

