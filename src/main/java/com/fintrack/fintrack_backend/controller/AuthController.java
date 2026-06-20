package com.fintrack.fintrack_backend.controller;

import com.fintrack.fintrack_backend.dto.LoginRequest;
import com.fintrack.fintrack_backend.dto.RegisterRequest;
import com.fintrack.fintrack_backend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authservice;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return authservice.register(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return authservice.login(request);
    }
}
