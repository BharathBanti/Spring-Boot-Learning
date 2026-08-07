package com.banti.spring_core_demo.topic08_lazy_initialization;

import org.springframework.stereotype.Component;

@Component
public class RefundService {

    public RefundService(){
        System.out.println("RefundService bean is created at Start-Up");
    }

    public void requestRefund(NotificationService notificationService){
        System.out.println("Refund requested successfully");
        notificationService.sendNotification("Your request for refund has submitted successfully");
    }
}
