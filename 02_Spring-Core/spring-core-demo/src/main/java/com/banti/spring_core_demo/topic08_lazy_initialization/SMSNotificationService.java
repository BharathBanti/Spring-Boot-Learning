package com.banti.spring_core_demo.topic08_lazy_initialization;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class SMSNotificationService implements NotificationService {
    @Override
    public void sendNotification(String message){
        System.out.println("Sending SMS notification : " + message);
    }
}
