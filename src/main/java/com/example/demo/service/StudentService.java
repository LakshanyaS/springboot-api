package com.example.demo.service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student saveStudent(Student s) {
        return studentRepository.save(s);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getById(Long id) {
        return studentRepository.findById(id)
            .orElseThrow(() ->
                new RuntimeException("Student not found"));
    }

    public List<Student> getByDepartment(String dept) {
        return studentRepository.findByDepartment(dept);
    }

    public Student updateStudent(Long id, Student request) {
        Student student = studentRepository.findById(id)
            .orElse(null);
        if (student != null) {
            student.setName(request.getName());
            student.setEmail(request.getEmail());
            student.setDepartment(request.getDepartment());
            student.setAge(request.getAge());
            return studentRepository.save(student);
        }
        return null;
    }

    public void deleteById(Long id) {
        studentRepository.deleteById(id);
    }

    @Transactional
    public void deleteByName(String name) {
        studentRepository.deleteByNameIgnoreCase(name);
    }
}