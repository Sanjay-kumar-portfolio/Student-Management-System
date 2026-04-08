package com.sanjay.studentapp;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    StudentService service;

    @GetMapping
    public List<StudentDTO> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public StudentDTO getStudentById(@PathVariable int id){
        return service.getStudentById(id);
    }

    @PostMapping
    public String addStudent(@Valid @RequestBody StudentDTO dto){
        return service.addStudent(dto);
    }

    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id,@RequestBody StudentDTO dto){
        return service.updateStudent(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id){
        return service.deleteStudent(id);
    }
}