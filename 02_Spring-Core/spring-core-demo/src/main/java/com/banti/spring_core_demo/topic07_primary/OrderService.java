package com.banti.spring_core_demo.topic07_primary;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private NotificationService notificationService;

    @Autowired
    public OrderService(NotificationService notificationService){
        this.notificationService = notificationService;
    }

    public void placeOrder(){
        System.out.println("Order places successfully");
        notificationService.sendNotification("Your order has been placed successfully");
    }
}
