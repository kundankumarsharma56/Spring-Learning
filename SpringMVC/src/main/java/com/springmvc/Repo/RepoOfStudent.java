package com.springmvc.Repo;

import com.springmvc.Entity.StudentData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepoOfStudent extends JpaRepository<StudentData, Integer> {
}
