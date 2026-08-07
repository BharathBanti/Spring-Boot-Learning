package com.banti.spring_core_demo.topic05_field_injection;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class FieldInjectionMain {
    public static void main(String[] args){
        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext("com.banti.spring_core_demo.topic05_field_injection");

        OrderService orderService = context.getBean(OrderService.class);

        orderService.placeOrder();
    }
}
