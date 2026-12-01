package com.restapi_mvc.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "studentTable")
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_Id")
    private Long studentId;
    @Column(name = "student_Name")
    private String studentName;
    @Column(name = "student_Email")
    private String studentEmail;
}
