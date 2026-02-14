package com.notifyhub.adapter;

/**
 * EmailServiceAdapter
 * Adapter Pattern - Adapts legacy email service to modern interface
 */
public class EmailServiceAdapter implements ModernNotificationChannel {
    private LegacyEmailService legacyService;

    public EmailServiceAdapter(LegacyEmailService legacyService) {
        this.legacyService = legacyService;
    }

    @Override
    public void send(String title, String message, String recipient) {
        legacyService.sendEmail(recipient, title, message);
    }

    @Override
    public String getChannelName() {
        return "LEGACY_EMAIL_ADAPTER";
    }
}

