package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/data")
public class DataController {

    @GetMapping("/dashboard")
    public String getDashboardData() {
        return "Secure data from Service A - You are authenticated!";
    }
}