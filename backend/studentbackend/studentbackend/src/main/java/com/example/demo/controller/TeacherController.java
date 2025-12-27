package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Teacher;
import com.example.demo.repository.TeacherRepository;

@RestController
@RequestMapping("/api/teachers")
@CrossOrigin("http://localhost:3000")
public class TeacherController {

    @Autowired
    private TeacherRepository repository;

    // SIGNUP
    @PostMapping("/signup")
    public Teacher signup(@RequestBody Teacher teacher) {
        return repository.save(teacher);
    }

    // LOGIN
    @PostMapping("/login")
    public Teacher login(@RequestBody Teacher teacher) {
        return repository.findByTeacherIdAndPassword(
                teacher.getTeacherId(),
                teacher.getPassword()
        );
    }
}
