package com.skillsync.service;

import com.skillsync.dto.SkillRequest;
import com.skillsync.dto.SkillResponse;

import java.util.List;

public interface SkillService {

    SkillResponse addSkill(SkillRequest request);

    List<SkillResponse> getSkillsByUserId(Long userId);

}