package com.banti.spring_core_demo.topic07_primary;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class RefundService {
    private final NotificationService notificationService;

    @Autowired
    public RefundService(@Qualifier("whatsappNotificationService") NotificationService notificationService){
        this.notificationService = notificationService;
    }

    public void requestRefund(){
        System.out.println("Refund requested successfully");
        notificationService.sendNotification("Your request for refund has submitted successfully");
    }
}
