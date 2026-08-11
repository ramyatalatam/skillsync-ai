package com.skillsync.controller;

import com.skillsync.entity.Job;
import com.skillsync.entity.JobApplication;
import com.skillsync.entity.Student;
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

    // Apply for Job
    @PostMapping
    public JobApplication apply(@RequestBody JobApplication application) {
        return service.apply(application);
    }

    // Get Applications of a Student by Student ID or User ID
    @GetMapping("/student/{studentId}")
    public List<JobApplication> getStudentApplications(
            @PathVariable Long studentId) {

        return service.getApplicationsByStudentId(studentId);
    }

    // Legacy support for POST /student body request
    @PostMapping("/student")
    public List<JobApplication> getStudentApplicationsLegacy(
            @RequestBody Student student) {

        if (student != null && student.getId() != null) {
            return service.getApplicationsByStudentId(student.getId());
        }
        return service.getApplicationsByStudent(student);
    }

    // Get Applications of a Job by Job ID
    @GetMapping("/job/{jobId}")
    public List<JobApplication> getJobApplications(
            @PathVariable Long jobId) {

        return service.getApplicationsByJobId(jobId);
    }

    // Legacy support for POST /job body request
    @PostMapping("/job")
    public List<JobApplication> getJobApplicationsLegacy(
            @RequestBody Job job) {

        if (job != null && job.getId() != null) {
            return service.getApplicationsByJobId(job.getId());
        }
        return service.getApplicationsByJob(job);
    }

    // Get All Applications
    @GetMapping
    public List<JobApplication> getAllApplications() {
        return service.getAllApplications();
    }
}