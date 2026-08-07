package com.banti.spring_core_demo.topic06_qualifiers;

import org.springframework.stereotype.Component;

@Component("EmailNotificationService")
public class EmailNotificationService implements NotificationService{
    @Override
    public void sendNotification(String message){
        System.out.println("Sending EMAIL notification : " + message);
    }
}
