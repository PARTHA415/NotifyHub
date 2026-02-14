package com.notifyhub.adapter;

/**
 * LegacyEmailService Interface
 * Adapter Pattern - Legacy email service interface
 */
public interface LegacyEmailService {
    void sendEmail(String to, String subject, String body);
}

