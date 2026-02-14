package com.notifyhub.adapter;

/**
 * LegacySMSService Interface
 * Adapter Pattern - Legacy SMS service interface
 */
public interface LegacySMSService {
    void sendSMS(String phoneNumber, String text);
}

