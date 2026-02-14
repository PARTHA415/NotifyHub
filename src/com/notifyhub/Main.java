package com.notifyhub;

import com.notifyhub.strategy.*;
import com.notifyhub.observer.*;
import com.notifyhub.decorator.*;
import com.notifyhub.factory.*;
import com.notifyhub.builder.*;
import com.notifyhub.singleton.*;
import com.notifyhub.adapter.*;

/**
 * Main Class: Comprehensive Notification System Demonstration
 * Demonstrates multiple design patterns in a notification system
 *
 * Patterns Included:
 * 1. STRATEGY PATTERN - Different notification strategies
 * 2. OBSERVER PATTERN - Publisher-Subscriber mechanism
 * 3. DECORATOR PATTERN - Adding behavior dynamically
 * 4. FACTORY PATTERN - Creating notifications without specifying exact classes
 * 5. BUILDER PATTERN - Constructing complex notification objects
 * 6. SINGLETON PATTERN - Single instance service manager
 * 7. ADAPTER PATTERN - Making legacy services compatible
 */
public class Main {
    public static void main(String[] args) {
        printHeader();

        demoStrategyPattern();
        demoObserverPattern();
        demoDecoratorPattern();
        demoFactoryPattern();
        demoBuilderPattern();
        demoSingletonPattern();
        demoAdapterPattern();

        printFooter();
    }

    private static void printHeader() {
        System.out.println("\n========================================");
        System.out.println("NOTIFYHUB - DESIGN PATTERNS DEMO");
        System.out.println("========================================\n");
    }

    private static void printFooter() {
        System.out.println("\n========================================");
        System.out.println("DEMO COMPLETED SUCCESSFULLY");
        System.out.println("========================================\n");
    }

    private static void demoStrategyPattern() {
        System.out.println("\n[1] STRATEGY PATTERN - Runtime Strategy Selection");
        System.out.println("====================================================\n");

        NotificationContext context = new NotificationContext(new EmailStrategy());

        System.out.println("Using EMAIL strategy:");
        context.sendNotification("Welcome", "Welcome to our system", "user@example.com");

        System.out.println("Switching to SMS strategy:");
        context.setStrategy(new SMSStrategy());
        context.sendNotification("Verification", "Your code is 123456", "+1234567890");

        System.out.println("Switching to PUSH strategy:");
        context.setStrategy(new PushStrategy());
        context.sendNotification("Update", "New version available", "device-001");

        System.out.println("Switching to SLACK strategy:");
        context.setStrategy(new SlackStrategy());
        context.sendNotification("Alert", "Build completed", "#dev-channel");
    }

    private static void demoObserverPattern() {
        System.out.println("\n[2] OBSERVER PATTERN - Publisher-Subscriber Model");
        System.out.println("===================================================\n");

        NotificationSubject subject = new NotificationSubject();

        Observer emailObs = new EmailObserver("admin@company.com");
        Observer smsObs = new SMSObserver("+1987654321");
        Observer pushObs = new PushObserver("mobile-device-001");
        Observer logObs = new LogObserver();

        subject.attach(emailObs);
        subject.attach(smsObs);
        subject.attach(pushObs);
        subject.attach(logObs);
        System.out.println();

        NotificationEvent event = new NotificationEvent(
                "System Maintenance",
                "Scheduled maintenance will occur tonight at 2 AM",
                "ALERT"
        );

        System.out.println("[SYSTEM] Publishing notification...\n");
        subject.notifyAllObservers(event);

        System.out.println("\nDetaching SMS Observer...\n");
        subject.detach(smsObs);

        NotificationEvent event2 = new NotificationEvent(
                "Feature Release",
                "New dashboard feature is now available",
                "ANNOUNCEMENT"
        );

        System.out.println("[SYSTEM] Publishing second notification...\n");
        subject.notifyAllObservers(event2);
    }

    private static void demoDecoratorPattern() {
        System.out.println("\n[3] DECORATOR PATTERN - Adding Behavior Dynamically");
        System.out.println("====================================================\n");

        System.out.println("Simple notification:");
        NotificationComponent simple = new SimpleNotification("Info", "Simple message", "user@example.com");
        simple.send();
        System.out.println("Description: " + simple.getDescription() + "\n");

        System.out.println("With encryption decorator:");
        NotificationComponent encrypted = new EncryptionDecorator(simple);
        encrypted.send();
        System.out.println("Description: " + encrypted.getDescription() + "\n");

        System.out.println("With encryption and logging decorators:");
        NotificationComponent encryptedLogged = new LoggingDecorator(encrypted);
        encryptedLogged.send();
        System.out.println("Description: " + encryptedLogged.getDescription() + "\n");

        System.out.println("With encryption, logging, and priority decorators:");
        NotificationComponent fullDecorated = new PriorityDecorator(encryptedLogged, "HIGH");
        fullDecorated.send();
        System.out.println("Description: " + fullDecorated.getDescription() + "\n");
    }

    private static void demoFactoryPattern() {
        System.out.println("\n[4] FACTORY PATTERN - Creating Objects Through Factory");
        System.out.println("=====================================================\n");

        Notification emailNotif = NotificationFactoryProvider.createNotification(
                NotificationType.EMAIL, "Invoice", "Your invoice is ready", "customer@example.com"
        );
        System.out.println("[FACTORY] Created: " + emailNotif.getType());
        emailNotif.send();

        Notification smsNotif = NotificationFactoryProvider.createNotification(
                NotificationType.SMS, "OTP", "Your OTP is 456789", "+1112223333"
        );
        System.out.println("[FACTORY] Created: " + smsNotif.getType());
        smsNotif.send();

        Notification pushNotif = NotificationFactoryProvider.createNotification(
                NotificationType.PUSH, "Reminder", "You have a pending task", "device-android-001"
        );
        System.out.println("[FACTORY] Created: " + pushNotif.getType());
        pushNotif.send();

        Notification slackNotif = NotificationFactoryProvider.createNotification(
                NotificationType.SLACK, "Deploy", "Deployment completed successfully", "#deployments"
        );
        System.out.println("[FACTORY] Created: " + slackNotif.getType());
        slackNotif.send();
    }

    private static void demoBuilderPattern() {
        System.out.println("\n[5] BUILDER PATTERN - Constructing Complex Objects");
        System.out.println("===================================================\n");

        System.out.println("Simple notification:");
        BuiltNotification simple = new NotificationBuilder()
                .title("Hello")
                .message("Welcome")
                .recipient("user@example.com")
                .type("EMAIL")
                .build();
        simple.send();

        System.out.println("Complex notification with multiple channels and features:");
        BuiltNotification complex = new NotificationBuilder()
                .title("Critical Alert")
                .message("Database connection lost")
                .recipient("ops-team@company.com")
                .type("MULTI-CHANNEL")
                .priority("CRITICAL")
                .addChannel("EMAIL")
                .addChannel("SMS")
                .addChannel("SLACK")
                .retryCount(3)
                .withEncryption(true)
                .withLogging(true)
                .build();
        complex.send();
    }

    private static void demoSingletonPattern() {
        System.out.println("\n[6] SINGLETON PATTERN - Single Instance Service Manager");
        System.out.println("=======================================================\n");

        NotificationServiceManager service1 = NotificationServiceManager.getInstance();

        service1.sendNotification("Registration", "Welcome to our platform", "newuser@example.com");
        service1.sendNotification("Confirmation", "Please confirm your email", "newuser@example.com");
        service1.sendNotification("Promotion", "Special offer just for you", "newuser@example.com");

        NotificationServiceManager service2 = NotificationServiceManager.getInstance();
        service2.sendNotification("Reminder", "Complete your profile", "newuser@example.com");

        System.out.println("service1 == service2: " + (service1 == service2) + "\n");

        service1.printStatistics();
    }

    private static void demoAdapterPattern() {
        System.out.println("\n[7] ADAPTER PATTERN - Adapting Legacy Systems");
        System.out.println("==============================================\n");

        LegacyEmailService legacyEmail = new LegacyEmailServiceImpl();
        LegacySMSService legacySMS = new LegacySMSServiceImpl();
        LegacyWebhookService legacyWebhook = new LegacyWebhookServiceImpl();

        ModernNotificationChannel emailAdapter = new EmailServiceAdapter(legacyEmail);
        ModernNotificationChannel smsAdapter = new SMSServiceAdapter(legacySMS);
        ModernNotificationChannel webhookAdapter = new WebhookServiceAdapter(legacyWebhook);

        System.out.println("[ADAPTER] Using adapted legacy email service:");
        emailAdapter.send("Invoice", "Your invoice is ready", "customer@example.com");

        System.out.println("[ADAPTER] Using adapted legacy SMS service:");
        smsAdapter.send("Verification", "Verify your account", "+1111111111");

        System.out.println("[ADAPTER] Using adapted legacy webhook service:");
        webhookAdapter.send("Event", "Important event occurred", "https://api.example.com/webhook");
    }
}

