package com.demo;

import com.demo.config.AppConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

// Spring app entry point
public class Main {
    public static void main(String[] args) {
        // initialize the Spring Container
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // start the app
        MyController myController = context.getBean(MyController.class);
        myController.startApp();

        //shutdown
        context.registerShutdownHook();
    }
}
