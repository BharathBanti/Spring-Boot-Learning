package com.bharath.springboot.demo.firstJavaApp.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {

    @Value("${info.app.name}")
    private String appName;

    @Value("${info.app.description}")
    private String appDescription;

    @Value("${info.app.version}")
    private String appVersion;

    @GetMapping("/appinfo")
    public String appInfo() {
        return appName + " - " + appDescription + " - " + appVersion;
    }

    // expose "/" that return Hello World!
    @GetMapping("/")
    public String sayHello(){
        return "Hello World";
    }

    // expose a new endpoint for "workout"
    @GetMapping("/workout")
    public String workout(){
        return "Do a hard workout! Bharath!";
    }

    // expose a new endpoint for "news"
    @GetMapping("/news")
    public String news(){
        return "Read news!";
    }
}
