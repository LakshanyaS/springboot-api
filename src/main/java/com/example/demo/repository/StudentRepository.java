package com.example.demo.repository;

import com.example.demo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository
    extends JpaRepository<Student, Long> {

    List<Student> findByDepartment(String department);

    List<Student> findByNameIgnoreCase(String name);

    void deleteByNameIgnoreCase(String name);
}