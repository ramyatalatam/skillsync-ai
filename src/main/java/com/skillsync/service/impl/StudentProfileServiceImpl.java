package com.skillsync.service.impl;


import com.skillsync.dto.StudentProfileRequest;
import com.skillsync.dto.StudentProfileResponse;
import com.skillsync.entity.StudentProfile;
import com.skillsync.repository.StudentProfileRepository;
import com.skillsync.service.StudentProfileService;

import org.springframework.stereotype.Service;


@Service
public class StudentProfileServiceImpl 
        implements StudentProfileService {


    private final StudentProfileRepository repository;


    public StudentProfileServiceImpl(
            StudentProfileRepository repository) {

        this.repository = repository;
    }



    @Override
    public StudentProfileResponse createProfile(
            StudentProfileRequest request) {


        // DTO -> Entity conversion

        StudentProfile profile = new StudentProfile();


        profile.setUserId(request.getUserId());

        profile.setCollegeName(
                request.getCollegeName()
        );

        profile.setDegree(
                request.getDegree()
        );

        profile.setBranch(
                request.getBranch()
        );

        profile.setSkills(
                request.getSkills()
        );

        profile.setGithubLink(
                request.getGithubLink()
        );

        profile.setLinkedinLink(
                request.getLinkedinLink()
        );

        profile.setResumeLink(
                request.getResumeLink()
        );



        // Save data into MySQL

        StudentProfile savedProfile =
                repository.save(profile);



        // Entity -> Response DTO

        StudentProfileResponse response =
                new StudentProfileResponse();


        response.setId(savedProfile.getId());

        response.setUserId(savedProfile.getUserId());

        response.setCollegeName(
                savedProfile.getCollegeName()
        );

        response.setDegree(
                savedProfile.getDegree()
        );

        response.setBranch(
                savedProfile.getBranch()
        );

        response.setSkills(
                savedProfile.getSkills()
        );

        response.setGithubLink(
                savedProfile.getGithubLink()
        );

        response.setLinkedinLink(
                savedProfile.getLinkedinLink()
        );

        response.setResumeLink(
                savedProfile.getResumeLink()
        );


        return response;

    }

}