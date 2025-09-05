package com.example.controller;

import com.example.exception.ResourceNotFoundException;
import com.example.service.GreetingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/greet")
public class GreetingController {

    private final GreetingService greetingService;

    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping("/{name}")
    public String greet(@PathVariable String name) {
        return greetingService.greet(name);
    }

    @GetMapping("/test")
    public String testEndpoint() {
        throw new ResourceNotFoundException("Resource not found!");
    }
}
