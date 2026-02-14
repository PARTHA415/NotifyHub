package com.notifyhub.adapter;

/**
 * LegacyEmailServiceImpl
 * Adapter Pattern - Legacy email service implementation
 */
public class LegacyEmailServiceImpl implements LegacyEmailService {
    @Override
    public void sendEmail(String to, String subject, String body) {
        System.out.println("[LEGACY EMAIL] Sending to: " + to);
        System.out.println("  Subject: " + subject);
        System.out.println("  Body: " + body);
    }
}

