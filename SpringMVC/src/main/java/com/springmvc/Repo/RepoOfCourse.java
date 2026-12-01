package com.springmvc.Repo;

import com.springmvc.Entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RepoOfCourse extends JpaRepository<Course, Integer> {
    Optional<Course> findByCourseName(String courseName);
}