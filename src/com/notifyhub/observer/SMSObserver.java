package com.notifyhub.observer;

/**
 * SMSObserver
 * Observer Pattern - SMS observer implementation
 */
public class SMSObserver implements Observer {
    private String phoneNumber;

    public SMSObserver(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void update(NotificationEvent event) {
        System.out.println("  [SMS OBSERVER] " + getObserverName());
        System.out.println("    Received: " + event.getTitle());
        System.out.println("    To: " + phoneNumber);
    }

    @Override
    public String getObserverName() {
        return "SMSObserver(" + phoneNumber + ")";
    }
}

