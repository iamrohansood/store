package com.springboot.store.notificationexercise;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class NotificationManager {
//    private final NotificationService notificationService;
    private final Map<String, NotificationService> notificationServices;
    public NotificationManager(Map<String, NotificationService> notificationServices) {
        System.out.println(notificationServices.keySet());
        this.notificationServices = notificationServices;
    }

    public void sendNotification(String notificationService, String message) {
        notificationServices.get(notificationService).sendNotification(message);
    }
}
