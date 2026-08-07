package com.banti.spring_core_demo.topic07_primary;

import org.springframework.stereotype.Component;

@Component("EmailNotificationService")
public class EmailNotificationService implements NotificationService {
    @Override
    public void sendNotification(String message){
        System.out.println("Sending EMAIL notification : " + message);
    }
}
