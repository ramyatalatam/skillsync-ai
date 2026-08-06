package com.skillsync.controller;

import com.skillsync.entity.JobApplication;
import com.skillsync.service.JobApplicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job-applications")
@CrossOrigin(origins = "http://localhost:5173")
public class JobApplicationController {

    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    // Apply Job
    @PostMapping
    public JobApplication apply(@RequestBody JobApplication application) {
        return service.apply(application);
    }

    // My Applications
    @GetMapping("/{userId}")
    public List<JobApplication> getMyApplications(
            @PathVariable Long userId) {

        return service.getApplicationsByUser(userId);
    }

    // Admin
    @GetMapping
    public List<JobApplication> getAll() {
        return service.getAllApplications();
    }
}