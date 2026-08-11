package com.skillsync.service.impl;

import com.skillsync.dto.*;
import com.skillsync.entity.Student;
import com.skillsync.repository.StudentRepository;
import com.skillsync.service.*;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentDashboardServiceImpl
        implements StudentDashboardService {

    private final StudentProfileService studentProfileService;
    private final SkillService skillService;
    private final ProjectService projectService;
    private final ResumeService resumeService;
    private final SavedJobService savedJobService;
    private final JobApplicationService jobApplicationService;
    private final StudentRepository studentRepository;

    public StudentDashboardServiceImpl(
            StudentProfileService studentProfileService,
            SkillService skillService,
            ProjectService projectService,
            ResumeService resumeService,
            SavedJobService savedJobService,
            JobApplicationService jobApplicationService,
            StudentRepository studentRepository) {

        this.studentProfileService = studentProfileService;
        this.skillService = skillService;
        this.projectService = projectService;
        this.resumeService = resumeService;
        this.savedJobService = savedJobService;
        this.jobApplicationService = jobApplicationService;
        this.studentRepository = studentRepository;
    }

    @Override
    public StudentDashboardResponse getDashboard(Long studentId) {

        // Resolve userId: check if parameter is a Student entity primary key or already a User ID
        Long targetUserId = studentId;
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        if (studentOpt.isPresent() && studentOpt.get().getUser() != null) {
            targetUserId = studentOpt.get().getUser().getId();
        }

        StudentDashboardResponse dashboard =
                new StudentDashboardResponse();

        dashboard.setProfile(
                studentProfileService.getProfileByUserId(targetUserId));

        dashboard.setSkills(
                skillService.getSkillsByUserId(targetUserId));

        dashboard.setProjects(
                projectService.getProjectsByUserId(targetUserId));

        return dashboard;
    }
}