package com.banti.spring_core_demo.topic09_bean_scopes;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class BeanScopeMain {
    public static void main(String[] args){
        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext("com.banti.spring_core_demo.topic09_bean_scopes");

        System.out.println("Requesting EmailNotificationService (Singleton) twice");
        EmailNotificationService email1 = context.getBean(EmailNotificationService.class);
        EmailNotificationService email2 = context.getBean(EmailNotificationService.class);
        System.out.println("email1 == email2 :" + (email1 == email2));
        email1.sendNotification("First Email");
        email2.sendNotification("Second Email");

        System.out.println("Requesting SMSNotificationService (Prototye) twice");
        SMSNotificationService sms1 = context.getBean(SMSNotificationService.class);
        SMSNotificationService sms2 = context.getBean(SMSNotificationService.class);
        System.out.println("sms1 == sms2 :" + (sms1 == sms2));
        sms1.sendNotification("First SMS");
        sms2.sendNotification("Second SMS");

        context.close();
    }
}
