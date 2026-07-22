package com.skillsync.controller;

import com.skillsync.dto.JobRequest;
import com.skillsync.dto.JobResponse;
import com.skillsync.service.JobService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    // Create Job
    @PostMapping
    public JobResponse createJob(
            @Valid @RequestBody JobRequest request) {

        return jobService.createJob(request);
    }

    // Get All Jobs
    @GetMapping
    public List<JobResponse> getAllJobs() {
        return jobService.getAllJobs();
    }

    // Get Jobs By Company
    @GetMapping("/company/{companyId}")
    public List<JobResponse> getJobsByCompany(
            @PathVariable Long companyId) {

        return jobService.getJobsByCompany(companyId);
    }
}