package com.banti.spring_core_demo.topic08_lazy_initialization;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class LazyMain {
    public static void main(String[] args){
        System.out.println("-- Starting Container --");
        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext("com.banti.spring_core_demo.topic08_lazy_initialization");

        System.out.println("-- Container Started (WhatsApp bean should NOT be created yet) --");

        OrderService orderService = context.getBean(OrderService.class);
        RefundService refundService = context.getBean(RefundService.class);

        orderService.placeOrder();

        System.out.println("-- About to fetch WhatsappNotificationService explicitly --");
        NotificationService whatsappNotificationService = context.getBean(WhatsappNotificationService.class);

        refundService.requestRefund(whatsappNotificationService);

        context.close();
    }
}
