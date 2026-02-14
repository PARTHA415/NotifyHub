package com.notifyhub.adapter;

/**
 * LegacyWebhookService Interface
 * Adapter Pattern - Legacy webhook service interface
 */
public interface LegacyWebhookService {
    void postWebhook(String url, String payload);
}

