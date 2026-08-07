package com.banti.spring_core_demo.topic11_prototype_destroy;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class PrototypeDestroyMain {
    public static void main(String[] args){
        System.out.println("Starting container");
        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext("com.banti.spring_core_demo.topic11_prototype_destroy");

        SMSNotificationService sms1 = context.getBean(SMSNotificationService.class);
        sms1.sendNotification("Your OTP is: 348754");

        System.out.println("Closing the Container");
        context.close();

        System.out.println("--- Container closed. Notice: no @PreDestroy message printed above for the prototype bean. ---");

        sms1.cleanup();
    }
}
