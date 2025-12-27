package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentRepository repository;

    // ADD student
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        student.calculateAttendance();   // auto calculate percentage
        return repository.save(student);
    }

    // VIEW all students
    @GetMapping
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // UPDATE student
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id,
                                 @RequestBody Student student) {

        Student old = repository.findById(id).orElse(null);

        if (old != null) {
            old.setName(student.getName());
            old.setEmail(student.getEmail());
            old.setDepartment(student.getDepartment());
            old.setDob(student.getDob());
            old.setTotalDays(student.getTotalDays());
            old.setPresentDays(student.getPresentDays());

            old.calculateAttendance(); // recalculate on update
            return repository.save(old);
        }

        return null;
    }
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        repository.deleteById(id);
    }

}
