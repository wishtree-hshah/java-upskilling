package com.example.simple.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SimpleTestController {

    @GetMapping("/admin/hello")
    public String adminOnly() {
        return "Hello Admin!";
    }

    @GetMapping("/user/hello")
    public String userOrAdmin() {
        return "Hello User!";
    }

    @GetMapping("/public/hello")
    public String publicEndpoint() {
        return "Hello Public!";
    }
}
