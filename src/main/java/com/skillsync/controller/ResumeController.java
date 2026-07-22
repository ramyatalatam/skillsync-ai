
package com.skillsync.controller;

import com.skillsync.dto.ResumeRequest;
import com.skillsync.dto.ResumeResponse;
import com.skillsync.service.ResumeService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resumes")
public class ResumeController {

    private final ResumeService resumeService;

    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @PostMapping
    public ResumeResponse uploadResume(
            @RequestBody ResumeRequest request) {

        return resumeService.uploadResume(request);
    }

    @GetMapping("/{userId}")
    public List<ResumeResponse> getResumes(
            @PathVariable Long userId) {

        return resumeService.getResumesByUserId(userId);
    }
}