package com.notifyhub.adapter;

/**
 * LegacyWebhookServiceImpl
 * Adapter Pattern - Legacy webhook service implementation
 */
public class LegacyWebhookServiceImpl implements LegacyWebhookService {
    @Override
    public void postWebhook(String url, String payload) {
        System.out.println("[LEGACY WEBHOOK] Posting to: " + url);
        System.out.println("  Payload: " + payload);
    }
}

