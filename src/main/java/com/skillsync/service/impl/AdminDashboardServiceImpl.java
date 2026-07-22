package com.skillsync.service.impl;

import com.skillsync.dto.AdminDashboardResponse;
import com.skillsync.repository.CompanyRepository;
import com.skillsync.repository.JobApplicationRepository;
import com.skillsync.repository.JobRepository;
import com.skillsync.repository.ProjectRepository;
import com.skillsync.repository.SkillRepository;
import com.skillsync.repository.UserRepository;
import com.skillsync.service.AdminDashboardService;

import org.springframework.stereotype.Service;

@Service
public class AdminDashboardServiceImpl implements AdminDashboardService {

    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;
    private final JobRepository jobRepository;
    private final JobApplicationRepository jobApplicationRepository;
    private final ProjectRepository projectRepository;
    private final SkillRepository skillRepository;

    public AdminDashboardServiceImpl(
            UserRepository userRepository,
            CompanyRepository companyRepository,
            JobRepository jobRepository,
            JobApplicationRepository jobApplicationRepository,
            ProjectRepository projectRepository,
            SkillRepository skillRepository) {

        this.userRepository = userRepository;
        this.companyRepository = companyRepository;
        this.jobRepository = jobRepository;
        this.jobApplicationRepository = jobApplicationRepository;
        this.projectRepository = projectRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    public AdminDashboardResponse getDashboard() {

        AdminDashboardResponse response = new AdminDashboardResponse();

        response.setTotalStudents(userRepository.count());
        response.setTotalCompanies(companyRepository.count());
        response.setTotalJobs(jobRepository.count());
        response.setTotalApplications(jobApplicationRepository.count());
        response.setTotalProjects(projectRepository.count());
        response.setTotalSkills(skillRepository.count());

        return response;
    }
}