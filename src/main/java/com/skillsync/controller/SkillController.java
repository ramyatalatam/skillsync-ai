package com.skillsync.controller;

import com.skillsync.dto.SkillRequest;
import com.skillsync.dto.SkillResponse;
import com.skillsync.service.SkillService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
public class SkillController {

    private final SkillService skillService;

    public SkillController(SkillService skillService) {
        this.skillService = skillService;
    }

    // Add a new skill
    @PostMapping("/add")
    public SkillResponse addSkill(
            @Valid @RequestBody SkillRequest request) {

        return skillService.addSkill(request);
    }

    // Get all skills of a user
    @GetMapping("/{userId}")
    public List<SkillResponse> getSkills(
            @PathVariable Long userId) {

        return skillService.getSkillsByUserId(userId);
    }
}