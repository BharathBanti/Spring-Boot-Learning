package com.banti.spring_core_demo.topic03_constructor_injection_behind_scenes;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class ReflectionBehindScenesDemo {
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {

        // Step 1: Resolve the dependency bean first (Spring does this via its bean registry)
        NotificationService notificationService = new EmailNotificationService();

        // Step 2: Get OrderService's constructor via reflection (Spring does this by scanning the class)
        Constructor<OrderService> constructor = OrderService.class.getConstructor(NotificationService.class);

        // Step 3: Reflectively invoke the constructor, passing the resolved dependency
        // This line is the reflective equivalent of: new OrderService(notificationService)
        OrderService orderService = constructor.newInstance(notificationService);

        // Step 4: Use the bean, exactly like getBean() would return it, ready to use
        orderService.placeOrder();
    }
}
