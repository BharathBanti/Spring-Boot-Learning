package com.banti.spring_core_demo.topic08_lazy_initialization;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class WhatsappNotificationService implements NotificationService {

    public WhatsappNotificationService(){
        System.out.println("WhatsappNotificationService bean CREATED (lazy - only now, on first use).");
    }

    @Override
    public void sendNotification(String message){
        System.out.println("Sending WHATSAPP notification : " + message);
    }
}
