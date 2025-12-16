package com.example.student.management.service;


import com.example.student.management.Criteria.StudentCriteria;
import com.example.student.management.entity.studentEntity;
import com.example.student.management.repositiory.studentRepositiory;
import com.example.student.management.specification.StudentSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class studentService {

    private final studentRepositiory repository;
    private final StudentSpecification studentSpecification;

    public studentService(studentRepositiory repository, StudentSpecification studentSpecification) {
        this.repository = repository;
        this.studentSpecification = studentSpecification;
    }

    public studentEntity addStudent(studentEntity student) {
        return repository.save(student);
    }
    public Page<studentEntity> getAllStudents(StudentCriteria criteria,int page, int size) {
        Pageable pageable = (page >= 0 && size > 0) ? PageRequest.of(page, size) : Pageable.unpaged();
        Specification<studentEntity> spec= studentSpecification.findByCriteria(criteria);
        return repository.findAll(spec,pageable);
    }

    public studentEntity updateStudent(Long id, studentEntity student) {
        studentEntity existingStudent = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
        existingStudent.setName(student.getName());
        existingStudent.setGender(student.getGender());
        existingStudent.setAge(student.getAge());
        return repository.save(existingStudent);
    }

}
