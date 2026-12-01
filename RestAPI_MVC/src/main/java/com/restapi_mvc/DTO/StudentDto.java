package com.restapi_mvc.DTO;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StudentDto {
    private Integer studentId;
    private String studentName;
    private String studentEmail;
}
