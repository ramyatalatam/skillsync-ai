package com.skillsync.controller;

import com.skillsync.entity.SavedJob;
import com.skillsync.security.SecurityUtils;
import com.skillsync.service.SavedJobService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/saved-jobs")
@CrossOrigin(origins = "http://localhost:5173")
public class SavedJobController {

    private final SavedJobService service;
    private final SecurityUtils securityUtils;

    public SavedJobController(SavedJobService service, SecurityUtils securityUtils) {
        this.service = service;
        this.securityUtils = securityUtils;
    }

    // Save Job
    @PostMapping
    public SavedJob saveJob(@RequestBody SavedJob savedJob) {

        securityUtils.verifyOwnershipOrAdmin(savedJob.getUserId());
        return service.saveJob(savedJob);
    }

    // Get Saved Jobs
    @GetMapping("/{userId}")
    public List<SavedJob> getSavedJobs(
            @PathVariable Long userId) {

        securityUtils.verifyOwnershipOrAdmin(userId);
        return service.getSavedJobs(userId);
    }

    // Delete Saved Job
    @DeleteMapping("/{id}")
    public void deleteSavedJob(
            @PathVariable Long id) {

        service.deleteSavedJob(id);
    }
}