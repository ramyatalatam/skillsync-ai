package com.skillsync.controller;

import com.skillsync.dto.LoginRequest;
import com.skillsync.dto.LoginResponse;
import com.skillsync.dto.RegisterRequest;
import com.skillsync.dto.UserResponse;
import com.skillsync.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // ===========================
    // Register User
    // ===========================
    @PostMapping("/register")
    public UserResponse registerUser(@RequestBody RegisterRequest request) {

        return userService.registerUser(request);
    }

    // ===========================
    // Login User
    // ===========================
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        return userService.login(request);
    }
}