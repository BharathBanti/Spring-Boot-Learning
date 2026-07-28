package com.banti.spring_core_demo.topic03_constructor_injection_behind_scenes;

import org.springframework.stereotype.Component;

public class EmailNotificationService implements NotificationService {

    @Override
    public void sendNotification(String message) {
        System.out.println("Sending EMAIL notification " + message);
    }
}
