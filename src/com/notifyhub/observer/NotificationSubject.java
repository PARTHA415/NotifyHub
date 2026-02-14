package com.notifyhub.observer;

import java.util.*;

/**
 * NotificationSubject
 * Observer Pattern - Concrete subject that manages observers
 */
public class NotificationSubject implements Subject {
    private List<Observer> observers = new ArrayList<>();

    @Override
    public void attach(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            System.out.println("[SUBJECT] Observer attached: " + observer.getObserverName());
        }
    }

    @Override
    public void detach(Observer observer) {
        if (observers.remove(observer)) {
            System.out.println("[SUBJECT] Observer detached: " + observer.getObserverName());
        }
    }

    @Override
    public void notifyAllObservers(NotificationEvent event) {
        System.out.println("[SUBJECT] Notifying " + observers.size() + " observer(s)...\n");
        for (Observer observer : observers) {
            observer.update(event);
        }
    }
}

