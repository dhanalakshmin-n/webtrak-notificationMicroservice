package com.webtrak.notification.controller;

import com.webtrak.notification.dto.SendEmailRequest;
import com.webtrak.notification.service.EmailNotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST API for sending email. Other services call this via WebClient.
 * No Kafka now.
 */
@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final EmailNotificationService emailNotificationService;

    @PostMapping("/email")
    public ResponseEntity<Void> sendEmail(@Valid @RequestBody SendEmailRequest request) {
        // TODO: delegate to emailNotificationService.sendEmail.
        emailNotificationService.sendEmail(request);
        return ResponseEntity.accepted().build();
    }
}
