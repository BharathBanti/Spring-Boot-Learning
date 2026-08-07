package com.banti.spring_core_demo.topic10_bean_lifecylce;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationService implements NotificationService{
    public EmailNotificationService(){
        System.out.println("1. Constructor called - Object being built");
    }

    @PostConstruct
    public void init(){
        System.out.println("2. @PostConstruct called - bean fully ready, running init logic (e.g., connecting to email server).");
    }

    @Override
    public void sendNotification(String message){
        System.out.println("3. Sending EMAIL notification: " + message);
    }

    @PreDestroy
    public void cleanUp(){
        System.out.println("4. @PreDestroy called - running cleanup logic (e.g., closing email server connection).");
    }
}
