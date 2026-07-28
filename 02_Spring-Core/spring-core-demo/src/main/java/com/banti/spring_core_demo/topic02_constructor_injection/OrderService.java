package com.banti.spring_core_demo.topic02_constructor_injection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    private final NotificationService notificationService;

    @Autowired
    public OrderService(NotificationService notificationService){
        this.notificationService = notificationService;
        System.out.println("OrderService constructor called - dependency injected.");
    }

    public void placeOrder(){
        System.out.println("Order placed Successfully");
        notificationService.sendNotification("Your order has been placed!");
    }
}
