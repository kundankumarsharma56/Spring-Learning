package com.SpringCore.DAO;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class UserDao {

    @PostConstruct
    public void init() {
        System.out.println("init methods");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("destroy methods");
    }

    public void getData() {
        System.out.println("Getting data from db...");
    }
}