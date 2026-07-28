package com.banti.spring_core_demo.topic03_constructor_injection_behind_scenes;

import org.springframework.beans.factory.annotation.Autowired;

public class OrderService {

    private final NotificationService notificationService;

    public OrderService(NotificationService notificationService){
        this.notificationService = notificationService;
        System.out.println("OrderService constructor called - dependency injected.");
    }

    public void placeOrder(){
        System.out.println("Order placed Successfully");
        notificationService.sendNotification("Your order has been placed!");
    }
}
