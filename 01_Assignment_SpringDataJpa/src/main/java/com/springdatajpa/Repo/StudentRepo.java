package com.springdatajpa.Repo;

import com.springdatajpa.entity.Student;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface StudentRepo extends CrudRepository<Student , Integer> {

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO Student_Details" +
            " (student_id, student_name, student_phone_no, student_father_name)" +
            " VALUES (?1, ?2, ?3, ?4)", nativeQuery = true)
    void insertStudent(int id, String name, String phone, String fatherName);

}
