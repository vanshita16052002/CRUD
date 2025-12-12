package com.example.crud.service;

import com.example.crud.entity.studentEntity;
import com.example.crud.repository.studentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
///
public class studentService {

    @Autowired
    private studentRepo repo;

    // CREATE
    public studentEntity addStudent(studentEntity student) {
        return repo.save(student);
    }

    // READ all
    public List<studentEntity> getAllStudents() {
        return repo.findAll();
    }

    // READ by ID
    public studentEntity getStudentById(String id) {
        return repo.findById(id).orElse(null);
    }

    // UPDATE
    public studentEntity updateStudent(String id, studentEntity newStudent) {
        return repo.findById(id).map(student -> {
            student.setName(newStudent.getName());
            student.setEmail(newStudent.getEmail());
            student.setAge(newStudent.getAge());
            return repo.save(student);
        }).orElse(null);
    }

    // DELETE
    public void deleteStudent(String id) {
        repo.deleteById(id);
    }
}
