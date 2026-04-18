package com.springboot.store.userregistrationexercise;

import org.springframework.beans.factory.annotation.Value;

public class EmailNotificationService implements NotificationService {
    @Value("${exercise.user-registration.mail.host:default-email-host}")
    private String emailHost;
    @Value("${exercise.user-registration.mail.port:1200}")
    private int emailPort;

    @Override
    public void sendNotification(String message, String email) {
        System.out.println("Email host: " + emailHost);
        System.out.println("Host port: " + emailPort);
        System.out.println("Sending Notification to Email: " + email);
        System.out.println("Message: " + message);
    }
}
