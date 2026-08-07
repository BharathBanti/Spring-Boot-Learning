package com.banti.spring_core_demo.topic09_bean_scopes;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Scope("prototype") // Explicit - new instance every time it's requested
@Component
public class SMSNotificationService implements NotificationService{
    int notificationCount = 0;

    public SMSNotificationService(){
        System.out.println("SMSNotificationService instance is created: " + this);
    }

    @Override
    public void sendNotification(String message){
        notificationCount++;
        System.out.println("Sending SMS notification #" + notificationCount + ": " + message);
    }
}
