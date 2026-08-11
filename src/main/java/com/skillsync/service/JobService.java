package com.skillsync.service;

import com.skillsync.dto.JobRecommendationResponse;
import com.skillsync.entity.Job;

import java.util.List;

public interface JobService {

    // Create or Update Job
    Job save(Job job);

    // Get all jobs
    List<Job> getAllJobs();

    // Get one job by ID
    Job getJob(Long id);

    // Delete job
    void delete(Long id);

    // ==========================
    // Advanced Features
    // ==========================

    // Get only active jobs
    List<Job> getActiveJobs();

    // Search jobs by location
    List<Job> searchByLocation(String location);

    // Search jobs by title
    List<Job> searchByTitle(String title);

    // Search jobs by required skills
    List<Job> searchBySkill(String skill);

    // Combined search with optional filters (active jobs only)
    List<Job> searchJobs(String title, String location, String skill);

    // Recommend jobs based on student skill match
    List<JobRecommendationResponse> getRecommendedJobs(Long userId);
}