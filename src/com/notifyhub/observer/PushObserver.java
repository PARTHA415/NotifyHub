package com.notifyhub.observer;

/**
 * PushObserver
 * Observer Pattern - Push notification observer implementation
 */
public class PushObserver implements Observer {
    private String deviceId;

    public PushObserver(String deviceId) {
        this.deviceId = deviceId;
    }

    @Override
    public void update(NotificationEvent event) {
        System.out.println("  [PUSH OBSERVER] " + getObserverName());
        System.out.println("    Received: " + event.getTitle());
        System.out.println("    Device: " + deviceId);
    }

    @Override
    public String getObserverName() {
        return "PushObserver(" + deviceId + ")";
    }
}

