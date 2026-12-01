package com.SpringCore.Application;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Application {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("Beans.xml");

        com.SpringCore.beans.PaymentService paymentService =
                context.getBean(com.SpringCore.beans.PaymentService.class);

        paymentService.doPayment(1999.36);
    }
}