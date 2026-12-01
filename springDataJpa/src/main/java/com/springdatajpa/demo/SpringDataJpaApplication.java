package com.springdatajpa.demo;

import com.springdatajpa.demo.Service.EmployeesService;
import com.springdatajpa.demo.entity.EmployeesEntity;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringDataJpaApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext cont =
        SpringApplication.run(SpringDataJpaApplication.class, args);

        EmployeesService employeesService = cont.getBean(EmployeesService.class);

        EmployeesEntity saveEntity = employeesService.employees("abc","IT",87869.69);

        System.out.println("Successfully Inserted Employee!");
        System.out.println("ID: " + saveEntity.getEmployeesId());
        System.out.println("Date Created: " + saveEntity.getDateCreated());
        System.out.println("Last Updated: " + saveEntity.getLastUpdated());


        EmployeesEntity updatedEntity =
                employeesService.updateEmployee(
                        saveEntity.getEmployeesId(),
                        "abc",
                        "HR",
                        90000.00
                );

        System.out.println("----- AFTER UPDATE -----");
        System.out.println("ID: " + updatedEntity.getEmployeesId());
        System.out.println("Date Created: " + updatedEntity.getDateCreated());
        System.out.println("Last Updated: " + updatedEntity.getLastUpdated());

        cont.close();
    }

}
