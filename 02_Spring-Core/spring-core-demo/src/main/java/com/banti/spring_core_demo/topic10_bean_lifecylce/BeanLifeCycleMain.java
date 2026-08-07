package com.banti.spring_core_demo.topic10_bean_lifecylce;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class BeanLifeCycleMain {
    public static void main(String[] args){
        System.out.println("Starting container");
        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext("com.banti.spring_core_demo.topic10_bean_lifecylce");

        EmailNotificationService emailService = context.getBean(EmailNotificationService.class);
        emailService.sendNotification("Your order has been placed successfully");

        System.out.println("Closing container");
        context.close();
    }
}
