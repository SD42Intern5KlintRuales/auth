package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/api/public")
    public String publicEndpoint(){
        return "Anyone can access this.";
    }

    @GetMapping("/api/profile")
    public String profileEndpoint(){
        return "Only logged-in users can access this.";
    }

    @GetMapping("/api/admin")
    public String adminEndpoint(){
        return "Only ADMIN users can access this.";
    }
}
