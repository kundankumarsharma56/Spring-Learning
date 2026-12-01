package com.SpringCore.DAO;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public UserDao UserDao(){
        return new UserDao();
    }
}
