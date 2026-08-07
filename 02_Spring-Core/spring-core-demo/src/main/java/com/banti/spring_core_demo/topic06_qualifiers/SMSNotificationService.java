package com.banti.spring_core_demo.topic06_qualifiers;

import org.springframework.stereotype.Component;

@Component
public class SMSNotificationService implements NotificationService{
    @Override
    public void sendNotification(String message){
        System.out.println("Sending SMS notification : " + message);
    }
}
