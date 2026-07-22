package com.skillsync.service.impl;

import com.skillsync.dto.SkillRequest;
import com.skillsync.dto.SkillResponse;
import com.skillsync.entity.Skill;
import com.skillsync.repository.SkillRepository;
import com.skillsync.service.SkillService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SkillServiceImpl implements SkillService {

    private final SkillRepository skillRepository;

    public SkillServiceImpl(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    @Override
    public SkillResponse addSkill(SkillRequest request) {

        Skill skill = new Skill();

        skill.setUserId(request.getUserId());
        skill.setSkillName(request.getSkillName());
        skill.setSkillLevel(request.getSkillLevel());

        Skill savedSkill = skillRepository.save(skill);

        SkillResponse response = new SkillResponse();

        response.setId(savedSkill.getId());
        response.setUserId(savedSkill.getUserId());
        response.setSkillName(savedSkill.getSkillName());
        response.setSkillLevel(savedSkill.getSkillLevel());

        return response;
    }

    @Override
    public List<SkillResponse> getSkillsByUserId(Long userId) {

        List<Skill> skills = skillRepository.findByUserId(userId);

        List<SkillResponse> responses = new ArrayList<>();

        for (Skill skill : skills) {

            SkillResponse response = new SkillResponse();

            response.setId(skill.getId());
            response.setUserId(skill.getUserId());
            response.setSkillName(skill.getSkillName());
            response.setSkillLevel(skill.getSkillLevel());

            responses.add(response);
        }

        return responses;
    }
}