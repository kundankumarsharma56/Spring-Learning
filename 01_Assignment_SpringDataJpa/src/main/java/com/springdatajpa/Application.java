package com.springdatajpa;

import com.springdatajpa.Repo.StudentRepo;
import com.springdatajpa.entity.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
     ConfigurableApplicationContext con =
             SpringApplication.run(Application.class, args);

        StudentRepo stRepo = con.getBean(StudentRepo.class);
        Student student = new Student();


    }
}
