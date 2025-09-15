package com.student_ms.codesnippet.controller;

import com.student_ms.codesnippet.model.StudentResponce;
import com.student_ms.codesnippet.model.StudentcreatRequest;
import com.student_ms.codesnippet.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/student")
@RefreshScope
public class StudentController {

    @Autowired
    StudentService studentService;
    @Value("${spring.profile.name}")
    private String s;
    @GetMapping("/test")
    public String tet(){
        return s;

    }

    @PostMapping("/create")
    public ResponseEntity<?> creatstudent(@RequestBody StudentcreatRequest creatStudent) {
        var studentResponce = studentService.creatStudent(creatStudent);
        return ResponseEntity.ok(studentResponce);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getstudentById(@PathVariable Long id) {
        var studentResponce = studentService.getStudentByid(id);
        return ResponseEntity.ok(studentResponce);
    }
}