package com.banti.spring_core_demo.topic01_di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    private NotificationService notificationService;

    @Autowired
    public OrderService(NotificationService notificationService){
        this.notificationService = notificationService;
    }

    public void placeOrder(){
        System.out.println("Order placed Successfully");
        notificationService.sendNotification("Your order has been placed!");
    }
}
