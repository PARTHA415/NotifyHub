package com.notifyhub.adapter;

/**
 * SMSServiceAdapter
 * Adapter Pattern - Adapts legacy SMS service to modern interface
 */
public class SMSServiceAdapter implements ModernNotificationChannel {
    private LegacySMSService legacyService;

    public SMSServiceAdapter(LegacySMSService legacyService) {
        this.legacyService = legacyService;
    }

    @Override
    public void send(String title, String message, String recipient) {
        String text = title + ": " + message;
        legacyService.sendSMS(recipient, text);
    }

    @Override
    public String getChannelName() {
        return "LEGACY_SMS_ADAPTER";
    }
}

