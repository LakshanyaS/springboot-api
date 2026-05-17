package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // ─────────────────────────────────────────────────────────
    // API 1: Save student to database
    // POST http://localhost:8080/api/students
    // Body: { "name":"John", "email":"john@gmail.com", "department":"CSE", "age":20 }
    // ─────────────────────────────────────────────────────────
    @PostMapping
    public ResponseEntity<Student> saveStudent(@RequestBody Student student) {
        Student saved = studentService.saveStudent(student);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // ─────────────────────────────────────────────────────────
    // API 2: Retrieve all students from database
    // GET http://localhost:8080/api/students
    // ─────────────────────────────────────────────────────────
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id) {
        return studentService.getById(id);
    }

    @GetMapping("/search")
    public List<Student> getByDept(
            @RequestParam String department) {
        return studentService.getByDepartment(department);
    }
    
    @PutMapping("/{id}")
    public Student update(@PathVariable Long id,
            @RequestBody Student request) {
        return studentService.updateStudent(id, request);
    }
    
    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable Long id) {
        studentService.deleteById(id);
        return "Deleted Student ID: " + id;
    }

    // NEW — DELETE by Name
    @DeleteMapping
    public List<Student> deleteByName(
            @RequestParam String name) {
        studentService.deleteByName(name);
        return studentService.getAllStudents();
    }
}
