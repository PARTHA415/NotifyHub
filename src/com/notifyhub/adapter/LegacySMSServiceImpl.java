package com.notifyhub.adapter;

/**
 * LegacySMSServiceImpl
 * Adapter Pattern - Legacy SMS service implementation
 */
public class LegacySMSServiceImpl implements LegacySMSService {
    @Override
    public void sendSMS(String phoneNumber, String text) {
        System.out.println("[LEGACY SMS] Sending to: " + phoneNumber);
        System.out.println("  Text: " + text);
    }
}

