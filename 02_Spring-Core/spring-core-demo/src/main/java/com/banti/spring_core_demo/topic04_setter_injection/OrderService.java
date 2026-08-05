package com.banti.spring_core_demo.topic04_setter_injection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private NotificationService notificationService;

    // no-arg constructor
    public OrderService(){
        System.out.println("OrderService no-arg constructor is called, but dependency is not injected yet.");
    }

    // setter injection
    @Autowired
    public void setNotificationService(NotificationService notificationService){
        System.out.println("setNotificationService() has called - dependency has injected now");
        this.notificationService = notificationService;
    }

    public void placeOrder(){
        System.out.println("Order placed successfully");
        notificationService.sendNotification("Your order has been placed succesfully");
    }
}
