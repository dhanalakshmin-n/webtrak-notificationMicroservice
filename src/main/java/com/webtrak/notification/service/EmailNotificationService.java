package com.webtrak.notification.service;

import com.webtrak.notification.dto.SendEmailRequest;

/**
 * Email notifications only. Retry once on failure; log failures.
 * No Kafka now (will be added later only for notifications).
 */
public interface EmailNotificationService {

    /**
     * Send email. Retry once on failure; log failures.
     */
    void sendEmail(SendEmailRequest request);
}
