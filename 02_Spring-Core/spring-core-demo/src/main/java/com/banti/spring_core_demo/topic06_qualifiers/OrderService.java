package com.banti.spring_core_demo.topic06_qualifiers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private NotificationService notificationService;

    @Autowired
    public OrderService(@Qualifier("EmailNotificationService") NotificationService notificationService){
        this.notificationService = notificationService;
    }

    public void placeOrder(){
        System.out.println("Order places successfully");
        notificationService.sendNotification("Your order has been placed successfully");
    }
}
