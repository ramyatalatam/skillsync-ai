package com.skillsync.controller;

import com.skillsync.dto.StudentProfileRequest;
import com.skillsync.dto.StudentProfileResponse;
import com.skillsync.service.StudentProfileService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student/profile")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentProfileController {

    private final StudentProfileService studentProfileService;

    public StudentProfileController(StudentProfileService studentProfileService) {
        this.studentProfileService = studentProfileService;
    }

    @PostMapping
    public StudentProfileResponse createProfile(
            @RequestBody StudentProfileRequest request) {

        return studentProfileService.createProfile(request);
    }

    @GetMapping("/{userId}")
    public StudentProfileResponse getProfile(
            @PathVariable Long userId) {

        return studentProfileService.getProfileByUserId(userId);
    }
}