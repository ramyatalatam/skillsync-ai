package com.skillsync.controller;

import com.skillsync.dto.ResumeRequest;
import com.skillsync.dto.ResumeResponse;
import com.skillsync.service.ResumeService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {

    private final ResumeService resumeService;

    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    // Upload Resume
    @PostMapping
    public ResumeResponse uploadResume(
            @Valid @RequestBody ResumeRequest request) {

        return resumeService.uploadResume(request);
    }

    // Get Resume
    @GetMapping("/{studentId}")
    public ResumeResponse getResume(
            @PathVariable Long studentId) {

        return resumeService.getResumeByStudentId(studentId);
    }
}