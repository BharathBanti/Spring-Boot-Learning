package com.banti.spring_core_demo.topic05_field_injection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    @Autowired
    private NotificationService notificationService;

    public OrderService(){
    }

    public void placeOrder(){
        System.out.println("Order placed successfully");
        notificationService.sendNotification("Your order placed successfully");
    }
}
