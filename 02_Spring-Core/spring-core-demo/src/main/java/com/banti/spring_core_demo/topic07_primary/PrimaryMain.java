package com.banti.spring_core_demo.topic07_primary;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class PrimaryMain {
    public static void main(String[] args){
        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext("com.banti.spring_core_demo.topic07_primary");

        OrderService orderService = context.getBean(OrderService.class);
        RefundService refundService = context.getBean(RefundService.class);

        orderService.placeOrder();
        refundService.requestRefund();
    }
}
