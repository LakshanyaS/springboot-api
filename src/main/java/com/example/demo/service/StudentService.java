package com.example.demo.service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Save student to database
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // Retrieve all students from database
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
