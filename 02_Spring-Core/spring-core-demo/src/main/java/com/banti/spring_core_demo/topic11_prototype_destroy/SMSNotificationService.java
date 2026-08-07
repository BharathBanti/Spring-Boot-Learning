package com.banti.spring_core_demo.topic11_prototype_destroy;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Scope("prototype")
@Component
public class SMSNotificationService implements NotificationService{

    @Override
    public void sendNotification(String message){
        System.out.println("Sending EMAIL notification: " + message);
    }

    public SMSNotificationService() {
        System.out.println("Constructor called - SMS service instance created: " + this);
    }

    @PostConstruct
    public void init() {
        System.out.println("@PostConstruct called - init logic ran for: " + this);
    }

    @PreDestroy
    public void cleanup() {
        // If this is a prototype bean, this line will NEVER print via context.close()
        System.out.println("@PreDestroy called - cleanup ran for: " + this);
    }

}
