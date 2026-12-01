package com.restapi_mvc.Service.Impl;

import com.restapi_mvc.DTO.StudentDto;
import com.restapi_mvc.Repo.StudentRepo;
import com.restapi_mvc.Service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImp implements StudentService {

    private final StudentRepo studentRepository;

    @Override
    public List<StudentDto> getAllStudent() {
        return studentRepository.findAll()
                .stream()
                .map(student -> {
                    return new StudentDto(
                            Math.toIntExact(student.getStudentId()),
                            student.getStudentName(),
                            student.getStudentEmail()
                    );
                })
                .toList();
    }
}