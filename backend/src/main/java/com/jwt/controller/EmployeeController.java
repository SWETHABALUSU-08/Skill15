package com.jwt.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
@CrossOrigin(origins = "*")
public class EmployeeController {

    @GetMapping("/profile")
    public String getProfile(Authentication authentication) {
        return "Welcome " + authentication.getName() + "! This is your employee profile.";
    }
}
