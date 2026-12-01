package com.springdatajpa.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;


@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Employees_Details")
@Entity
@Data
public class EmployeesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int employeesId;
    private String employeesName;
    private String dep;
    private double salary;


    @CreationTimestamp
    @Column(name = "date_Created", updatable = false)
    private LocalDate dateCreated;

    @UpdateTimestamp
    @Column(name = "last_Updated", insertable = false)
    private LocalDate lastUpdated;

}
