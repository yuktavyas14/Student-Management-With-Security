package com.example.student.management.controller;

import com.example.student.management.entity.AuthResponse;
import com.example.student.management.entity.UserEntity;
import com.example.student.management.util.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    // The controller asks Spring
    //Please give me someone who can check username + password
    //Please give me someone who can create JWT token
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }
//    User = student
//    Password = secret knock
//    Security = school gate
//    JWT Token = entry pass
//    Filter = guard at the gate
// Auth Controller(Teacher who gives entry pass)
@PostMapping("/login")
public AuthResponse login(@RequestBody UserEntity user) {
    // Authenticate username + password
    authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
    );

    // Generate JWT token
    String token = jwtUtil.generateToken(user.getUsername());

    // Return username + token
    return new AuthResponse(user.getUsername(), token);
}

}


