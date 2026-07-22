package com.smartcity.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);

    public void sendEmailNotification(String recipientEmail, String subject, String body) {
        logger.info("📧 [EMAIL NOTIFICATION DISPATCHED] To: {} | Subject: {} | Message: {}", recipientEmail, subject, body);
    }

    public void sendSmsAlert(String phoneNumber, String alertMessage) {
        logger.info("📱 [SMS ALERT DISPATCHED] To: {} | Alert: {}", phoneNumber, alertMessage);
    }

    public void broadcastEmergencyAlert(String area, String alertDetails) {
        logger.info("🚨 [GLOBAL EMERGENCY BROADCAST] Area: {} | Details: {}", area, alertDetails);
    }
}
