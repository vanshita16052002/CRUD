package com.example.crud.controller;

import com.example.crud.entity.studentEntity;
import com.example.crud.service.studentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class studentController {

    @Autowired
    private studentService service;

    // CREATE
    @PostMapping
    public studentEntity addStudent(@RequestBody studentEntity student) {
        return service.addStudent(student);
    }

    // READ all
    @GetMapping
    public List<studentEntity> getAllStudents() {
        return service.getAllStudents();
    }

    // READ by ID
    @GetMapping("/{id}")
    public studentEntity getStudentById(@PathVariable String id) {
        return service.getStudentById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public studentEntity updateStudent(@PathVariable String id, @RequestBody studentEntity student) {
        return service.updateStudent(id, student);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable String id) {
        service.deleteStudent(id);
        return "Student deleted successfully!";
    }
}
