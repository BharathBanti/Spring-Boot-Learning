package com.banti.spring_core_demo.topic06_qualifiers;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class QualifiersMain {
    public static void main(String[] args){
        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext("com.banti.spring_core_demo.topic06_qualifiers");

        OrderService orderService = context.getBean(OrderService.class);

        orderService.placeOrder();
    }
}
