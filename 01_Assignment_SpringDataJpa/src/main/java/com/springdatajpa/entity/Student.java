package com.springdatajpa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Student_Details")
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    private int studentId;
    private String studentName;
    private String studentPhoneNo;
    private  String StudentFatherName;
}
