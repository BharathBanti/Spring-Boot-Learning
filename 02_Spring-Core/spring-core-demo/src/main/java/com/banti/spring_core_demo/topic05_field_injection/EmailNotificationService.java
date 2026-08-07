package com.banti.spring_core_demo.topic05_field_injection;

import org.springframework.stereotype.Component;

@Component
public class EmailNotificationService implements NotificationService{
    @Override
    public void sendNotification(String message){
        System.out.println("Sending EMAIL notification " + message);
    }
}
