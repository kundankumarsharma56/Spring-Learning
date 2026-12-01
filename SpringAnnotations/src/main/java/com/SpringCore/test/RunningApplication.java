package com.SpringCore.test;

import com.SpringCore.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class RunningApplication {
    public static void main(String[] args) {
        ApplicationContext ct =
                new AnnotationConfigApplicationContext(AppConfig.class);
    }
}
