package com.SpringCore;

import com.SpringCore.DAO.AppConfig;
import com.SpringCore.DAO.UserDao;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        // 1. Create Spring container
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        UserDao userDao = context.getBean(UserDao.class);

        userDao.getData();

        context.close();
    }
}