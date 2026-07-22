package com.skillsync.service.impl;

import com.skillsync.dto.StudentProfileRequest;
import com.skillsync.dto.StudentProfileResponse;
import com.skillsync.entity.StudentProfile;
import com.skillsync.exception.ResourceNotFoundException;
import com.skillsync.repository.StudentProfileRepository;
import com.skillsync.service.StudentProfileService;

import org.springframework.stereotype.Service;

@Service
public class StudentProfileServiceImpl implements StudentProfileService {

    private final StudentProfileRepository studentProfileRepository;

    public StudentProfileServiceImpl(StudentProfileRepository studentProfileRepository) {
        this.studentProfileRepository = studentProfileRepository;
    }

    @Override
    public StudentProfileResponse createProfile(StudentProfileRequest request) {

        StudentProfile profile = new StudentProfile();

        profile.setUserId(request.getUserId());
        profile.setCollegeName(request.getCollegeName());
        profile.setDegree(request.getDegree());
        profile.setBranch(request.getBranch());
        profile.setSkills(request.getSkills());
        profile.setGithubLink(request.getGithubLink());
        profile.setLinkedinLink(request.getLinkedinLink());
        profile.setResumeLink(request.getResumeLink());

        StudentProfile savedProfile = studentProfileRepository.save(profile);

        StudentProfileResponse response = new StudentProfileResponse();

        response.setId(savedProfile.getId());
        response.setUserId(savedProfile.getUserId());
        response.setCollegeName(savedProfile.getCollegeName());
        response.setDegree(savedProfile.getDegree());
        response.setBranch(savedProfile.getBranch());
        response.setSkills(savedProfile.getSkills());
        response.setGithubLink(savedProfile.getGithubLink());
        response.setLinkedinLink(savedProfile.getLinkedinLink());
        response.setResumeLink(savedProfile.getResumeLink());

        return response;
    }

    @Override
    public StudentProfileResponse getProfileByUserId(Long userId) {

        StudentProfile profile = studentProfileRepository
                .findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Student Profile not found"));

        StudentProfileResponse response = new StudentProfileResponse();

        response.setId(profile.getId());
        response.setUserId(profile.getUserId());
        response.setCollegeName(profile.getCollegeName());
        response.setDegree(profile.getDegree());
        response.setBranch(profile.getBranch());
        response.setSkills(profile.getSkills());
        response.setGithubLink(profile.getGithubLink());
        response.setLinkedinLink(profile.getLinkedinLink());
        response.setResumeLink(profile.getResumeLink());

        return response;
    }
}