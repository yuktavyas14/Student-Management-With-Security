package com.example.student.management.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/home/normal")
    public String home() {
        return "Welcome, you are logged in!";
    }
}

