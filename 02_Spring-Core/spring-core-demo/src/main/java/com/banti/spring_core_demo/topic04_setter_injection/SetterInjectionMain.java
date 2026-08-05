package com.banti.spring_core_demo.topic04_setter_injection;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class SetterInjectionMain {
    public static void main(String[] args){
        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext("com.banti.spring_core_demo.topic04_setter_injection");
        OrderService orderService = context.getBean(OrderService.class);

        orderService.placeOrder();

        context.close();
    }
}
