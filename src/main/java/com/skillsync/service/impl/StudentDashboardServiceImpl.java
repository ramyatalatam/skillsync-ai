package com.skillsync.service.impl;

import com.skillsync.dto.*;
import com.skillsync.service.*;

import org.springframework.stereotype.Service;

@Service
public class StudentDashboardServiceImpl
        implements StudentDashboardService {

    private final StudentProfileService studentProfileService;
    private final SkillService skillService;
    private final ProjectService projectService;
    private final ResumeService resumeService;
    private final SavedJobService savedJobService;
    private final JobApplicationService jobApplicationService;

    public StudentDashboardServiceImpl(
            StudentProfileService studentProfileService,
            SkillService skillService,
            ProjectService projectService,
            ResumeService resumeService,
            SavedJobService savedJobService,
            JobApplicationService jobApplicationService) {

        this.studentProfileService = studentProfileService;
        this.skillService = skillService;
        this.projectService = projectService;
        this.resumeService = resumeService;
        this.savedJobService = savedJobService;
        this.jobApplicationService = jobApplicationService;
    }

    @Override
    public StudentDashboardResponse getDashboard(Long studentId) {

        StudentDashboardResponse dashboard =
                new StudentDashboardResponse();

        dashboard.setProfile(
                studentProfileService.getProfileByUserId(studentId));

        dashboard.setSkills(
                skillService.getSkillsByUserId(studentId));

        dashboard.setProjects(
                projectService.getProjectsByUserId(studentId));

        dashboard.setResume(
                resumeService.getResumeByStudentId(studentId));

        dashboard.setSavedJobs(
                savedJobService.getSavedJobs(studentId));

        dashboard.setAppliedJobs(
                jobApplicationService.getApplicationsByStudentId(studentId));

        return dashboard;
    }
}