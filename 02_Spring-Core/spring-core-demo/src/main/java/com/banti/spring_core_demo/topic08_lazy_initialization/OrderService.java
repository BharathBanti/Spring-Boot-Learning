package com.banti.spring_core_demo.topic08_lazy_initialization;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private NotificationService notificationService;

    @Autowired
    public OrderService(NotificationService notificationService){
        System.out.println("NotificationService bean is created at Start-Up");
        this.notificationService = notificationService;
    }

    public void placeOrder(){
        System.out.println("Order places successfully");
        notificationService.sendNotification("Your order has been placed successfully");
    }
}
