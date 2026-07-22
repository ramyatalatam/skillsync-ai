package com.skillsync.controller;

import com.skillsync.dto.StudentProfileRequest;
import com.skillsync.dto.StudentProfileResponse;
import com.skillsync.service.StudentProfileService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentProfileController {

    private final StudentProfileService studentProfileService;

    public StudentProfileController(
            StudentProfileService studentProfileService) {

        this.studentProfileService = studentProfileService;
    }

    // Create Student Profile
    @PostMapping("/profile")
    public ResponseEntity<StudentProfileResponse> createProfile(
            @Valid @RequestBody StudentProfileRequest request) {

        StudentProfileResponse response =
                studentProfileService.createProfile(request);

        return ResponseEntity.ok(response);
    }

}