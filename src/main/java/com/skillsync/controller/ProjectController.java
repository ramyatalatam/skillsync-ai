package com.skillsync.controller;

import com.skillsync.dto.ProjectRequest;
import com.skillsync.dto.ProjectResponse;
import com.skillsync.security.SecurityUtils;
import com.skillsync.service.ProjectService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;
    private final SecurityUtils securityUtils;

    public ProjectController(ProjectService projectService, SecurityUtils securityUtils) {
        this.projectService = projectService;
        this.securityUtils = securityUtils;
    }

    // Add Project
    @PostMapping
    public ProjectResponse addProject(
            @Valid @RequestBody ProjectRequest request) {

        securityUtils.verifyOwnershipOrAdmin(request.getUserId());
        return projectService.addProject(request);
    }

    // Get Projects by User
    @GetMapping("/{userId}")
    public List<ProjectResponse> getProjects(
            @PathVariable Long userId) {

        securityUtils.verifyOwnershipOrAdmin(userId);
        return projectService.getProjectsByUserId(userId);
    }
}