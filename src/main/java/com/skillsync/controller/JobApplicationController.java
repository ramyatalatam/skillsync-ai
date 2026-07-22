package com.skillsync.controller;

import com.skillsync.dto.JobApplicationRequest;
import com.skillsync.dto.JobApplicationResponse;
import com.skillsync.service.JobApplicationService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job-applications")
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    public JobApplicationController(
            JobApplicationService jobApplicationService) {

        this.jobApplicationService = jobApplicationService;
    }

    // Student applies for a job
    @PostMapping
    public JobApplicationResponse applyJob(
            @RequestBody JobApplicationRequest request) {

        return jobApplicationService.applyJob(request);
    }

    // View applications by student
    @GetMapping("/student/{studentId}")
    public List<JobApplicationResponse> getApplicationsByStudent(
            @PathVariable Long studentId) {

        return jobApplicationService
                .getApplicationsByStudent(studentId);
    }

    // View applications for a job
    @GetMapping("/job/{jobId}")
    public List<JobApplicationResponse> getApplicationsByJob(
            @PathVariable Long jobId) {

        return jobApplicationService
                .getApplicationsByJob(jobId);
    }
}