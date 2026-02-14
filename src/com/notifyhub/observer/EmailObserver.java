package com.notifyhub.observer;

/**
 * EmailObserver
 * Observer Pattern - Email observer implementation
 */
public class EmailObserver implements Observer {
    private String email;

    public EmailObserver(String email) {
        this.email = email;
    }

    @Override
    public void update(NotificationEvent event) {
        System.out.println("  [EMAIL OBSERVER] " + getObserverName());
        System.out.println("    Received: " + event.getTitle());
        System.out.println("    To: " + email);
    }

    @Override
    public String getObserverName() {
        return "EmailObserver(" + email + ")";
    }
}

