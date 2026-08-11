package com.skillsync.controller;

import com.skillsync.dto.SkillRequest;
import com.skillsync.dto.SkillResponse;
import com.skillsync.security.SecurityUtils;
import com.skillsync.service.SkillService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
public class SkillController {

    private final SkillService skillService;
    private final SecurityUtils securityUtils;

    public SkillController(SkillService skillService, SecurityUtils securityUtils) {
        this.skillService = skillService;
        this.securityUtils = securityUtils;
    }

    // Add a new skill
    @PostMapping("/add")
    public SkillResponse addSkill(
            @Valid @RequestBody SkillRequest request) {

        securityUtils.verifyOwnershipOrAdmin(request.getUserId());
        return skillService.addSkill(request);
    }

    // Get all skills of a user
    @GetMapping("/{userId}")
    public List<SkillResponse> getSkills(
            @PathVariable Long userId) {

        securityUtils.verifyOwnershipOrAdmin(userId);
        return skillService.getSkillsByUserId(userId);
    }
}