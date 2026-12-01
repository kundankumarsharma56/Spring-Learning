package com.restapi_mvc.Controller;

import com.restapi_mvc.Entity.StudentEntity;
import com.restapi_mvc.Repo.StudentRepo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentMagController {

    private final StudentRepo studentRepo;

    public StudentMagController(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    @GetMapping("/student")
    public List<StudentEntity> getStudent(){
        return studentRepo.findAll();
    }
}
