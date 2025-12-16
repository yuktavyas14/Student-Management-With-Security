package com.example.student.management.repositiory;


import com.example.student.management.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepositiory extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByUsername(String username);
}
