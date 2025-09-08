package com.example.jwt.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JwtTestController {

    // Accessible only by ADMIN role
    @GetMapping("/admin/hello")
    public String adminHello() {
        return "Hello Admin! You have full access.";
    }

    // Accessible by USER or ADMIN role
    @GetMapping("/user/hello")
    public String userHello() {
        return "Hello User! You have limited access.";
    }

    // Public endpoint, no authentication required
    @GetMapping("/public/hello")
    public String publicHello() {
        return "Hello Public! No authentication needed.";
    }
}
