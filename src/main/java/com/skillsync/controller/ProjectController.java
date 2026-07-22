package com.skillsync.controller;

import com.skillsync.dto.ProjectRequest;
import com.skillsync.dto.ProjectResponse;
import com.skillsync.service.ProjectService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // Add Project
    @PostMapping
    public ProjectResponse addProject(
            @Valid @RequestBody ProjectRequest request) {

        return projectService.addProject(request);
    }

    // Get Projects by User
    @GetMapping("/{userId}")
    public List<ProjectResponse> getProjects(
            @PathVariable Long userId) {

        return projectService.getProjectsByUserId(userId);
    }
}