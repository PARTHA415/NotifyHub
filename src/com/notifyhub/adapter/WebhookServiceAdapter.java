package com.notifyhub.adapter;

/**
 * WebhookServiceAdapter
 * Adapter Pattern - Adapts legacy webhook service to modern interface
 */
public class WebhookServiceAdapter implements ModernNotificationChannel {
    private LegacyWebhookService legacyService;

    public WebhookServiceAdapter(LegacyWebhookService legacyService) {
        this.legacyService = legacyService;
    }

    @Override
    public void send(String title, String message, String recipient) {
        String payload = "{\"title\": \"" + title + "\", \"message\": \"" + message + "\"}";
        legacyService.postWebhook(recipient, payload);
    }

    @Override
    public String getChannelName() {
        return "LEGACY_WEBHOOK_ADAPTER";
    }
}

