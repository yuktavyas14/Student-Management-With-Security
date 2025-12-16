package com.example.student.management.repositiory;

import com.example.student.management.entity.studentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;


@Repository
public interface studentRepositiory extends JpaRepository<studentEntity, Long>, JpaSpecificationExecutor<studentEntity> {
}
