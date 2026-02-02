package com.webtrak.notification.service.impl;

import com.webtrak.notification.dto.SendEmailRequest;
import com.webtrak.notification.service.EmailNotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * TODO: implement sendEmail using Spring Mail; retry once on failure; log failures to email_log.
 */
@Service
@RequiredArgsConstructor
public class EmailNotificationServiceImpl implements EmailNotificationService {

    @Value("${notification.retry-count:1}")
    private int retryCount;

    @Override
    public void sendEmail(SendEmailRequest request) {
        // TODO: send via JavaMailSender; on failure retry once; persist status and failure_reason to email_log.
        throw new UnsupportedOperationException("TODO: implement sendEmail");
    }
}
