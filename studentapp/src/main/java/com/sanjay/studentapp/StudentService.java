package com.sanjay.studentapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class StudentService {

    @Autowired
    StudentRepository repo;

    public List<StudentDTO> getAllStudents() {
        List<Student> students = repo.findAll();
        List<StudentDTO> dtoList = new ArrayList<>();

        for(Student s : students){
            StudentDTO dto = new StudentDTO();
            dto.setName(s.getName());
            dto.setCourse(s.getCourse());
            dtoList.add(dto);
        }
        return dtoList;
    }

    public StudentDTO getStudentById(int id){
        Student s = repo.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not Found"));

        StudentDTO dto = new StudentDTO();
        dto.setName(s.getName());
        dto.setCourse(s.getCourse());

        return dto;
    }

    public String addStudent(StudentDTO dto) {
        Student student = new Student();
        student.setName(dto.getName());
        student.setCourse(dto.getCourse());

        repo.save(student);
        return "Student Created 🔥";
    }

    public String updateStudent(int id, StudentDTO dto){
        Student student = repo.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found"));

        student.setName(dto.getName());
        student.setCourse(dto.getCourse());

        repo.save(student);
        return "Student updated";
    }

    public String deleteStudent(int id) {
        repo.deleteById(id);
        return " Student Deleted successfully";
    }
}
