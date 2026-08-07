package com.banti.spring_core_demo.topic09_bean_scopes;

import org.springframework.stereotype.Component;

@Component // no scope specified, so it is singleton default
public class EmailNotificationService implements NotificationService{
    int notificationCount = 0;

    public EmailNotificationService(){
        System.out.println("EmailNotificationService instance is created: " + this);
    }

    @Override
    public void sendNotification(String message){
        notificationCount++;
        System.out.println("Sending EMAIL notification #" + notificationCount + ": " + message);
    }
}
