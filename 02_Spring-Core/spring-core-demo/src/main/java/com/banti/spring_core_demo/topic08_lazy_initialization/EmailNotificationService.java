package com.banti.spring_core_demo.topic08_lazy_initialization;

import org.springframework.stereotype.Component;

@Component("EmailNotificationService")
public class EmailNotificationService implements NotificationService {
    public EmailNotificationService(){
        System.out.println("EmailNotificationService bean created at Start-Up.");
    }

    @Override
    public void sendNotification(String message){
        System.out.println("Sending EMAIL notification : " + message);
    }
}
