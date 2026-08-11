package com.skillsync.controller;

import com.skillsync.dto.JobRecommendationResponse;
import com.skillsync.entity.Job;
import com.skillsync.service.JobService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "http://localhost:5173")
public class JobController {

    private final JobService service;

    public JobController(JobService service) {
        this.service = service;
    }

    // Create Job
    @PostMapping
    public Job createJob(@RequestBody Job job) {
        return service.save(job);
    }

    // Get All Jobs
    @GetMapping
    public List<Job> getAllJobs() {
        return service.getAllJobs();
    }

    // Get Active Jobs
    @GetMapping("/active")
    public List<Job> getActiveJobs() {
        return service.getActiveJobs();
    }

    // Get Job By Id
    @GetMapping("/{id}")
    public Job getJobById(@PathVariable Long id) {
        return service.getJob(id);
    }

    // Search By Title
    @GetMapping("/search/title")
    public List<Job> searchByTitle(
            @RequestParam String title) {

        return service.searchByTitle(title);
    }

    // Search By Location
    @GetMapping("/search/location")
    public List<Job> searchByLocation(
            @RequestParam String location) {

        return service.searchByLocation(location);
    }

    // Search By Skill
    @GetMapping("/search/skill")
    public List<Job> searchBySkill(
            @RequestParam String skill) {

        return service.searchBySkill(skill);
    }

    // Delete Job
    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Long id) {

        service.delete(id);

        return "Job deleted successfully.";
    }

    // Recommend Jobs by student skill match
    @GetMapping("/recommendations")
    public List<JobRecommendationResponse> getRecommendations(@RequestParam Long userId) {
        return service.getRecommendedJobs(userId);
    }

    // Combined search: all params optional, active jobs only
    @GetMapping("/search")
    public List<Job> searchJobs(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String skill) {

        return service.searchJobs(title, location, skill);
    }
}