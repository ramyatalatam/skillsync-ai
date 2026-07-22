
package com.skillsync.controller;

import com.skillsync.dto.SavedJobRequest;
import com.skillsync.dto.SavedJobResponse;
import com.skillsync.service.SavedJobService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/saved-jobs")
public class SavedJobController {

    private final SavedJobService savedJobService;

    public SavedJobController(SavedJobService savedJobService) {
        this.savedJobService = savedJobService;
    }

    @PostMapping
    public SavedJobResponse saveJob(@RequestBody SavedJobRequest request) {
        return savedJobService.saveJob(request);
    }

    @GetMapping("/{studentId}")
    public List<SavedJobResponse> getSavedJobs(@PathVariable Long studentId) {
        return savedJobService.getSavedJobs(studentId);
    }
}