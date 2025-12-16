package com.example.student.management.controller;


import com.example.student.management.Criteria.StudentCriteria;
import com.example.student.management.entity.studentEntity;
import com.example.student.management.service.studentService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v5")
public class studentController {

    private final studentService studentService;

    public studentController(studentService studentService) {
        this.studentService = studentService;
    }


    @PostMapping("/add/students")
    public ResponseEntity<studentEntity> addStudent(@RequestBody studentEntity student) {
        studentEntity savedStudent = studentService.addStudent(student);
        return ResponseEntity.ok(savedStudent);
    }

    @GetMapping("/students")
    public ResponseEntity<Page<studentEntity>> getAllStudents( StudentCriteria criteria,@RequestParam(defaultValue = "0") int page,
                                                              @RequestParam(defaultValue = "0") int size) {
        Page<studentEntity> studentEntity= studentService.getAllStudents(criteria,page,size);
        return ResponseEntity.ok().body(studentEntity);
    }

    @PutMapping("/{id}/student")
    public ResponseEntity<studentEntity> updateStudent(@PathVariable Long id, @RequestBody studentEntity student) {
        studentEntity entity= studentService.updateStudent(id,student);
        return ResponseEntity.ok(entity);
    }


}
