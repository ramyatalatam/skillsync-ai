package com.skillsync.service.impl;

import com.skillsync.dto.CompanyDashboardResponse;
import com.skillsync.dto.CompanyResponse;
import com.skillsync.dto.JobApplicationResponse;
import com.skillsync.dto.JobResponse;
import com.skillsync.entity.Company;
import com.skillsync.entity.Job;
import com.skillsync.entity.JobApplication;
import com.skillsync.exception.ResourceNotFoundException;
import com.skillsync.repository.CompanyRepository;
import com.skillsync.repository.JobApplicationRepository;
import com.skillsync.repository.JobRepository;
import com.skillsync.service.CompanyDashboardService;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CompanyDashboardServiceImpl implements CompanyDashboardService {

    private final CompanyRepository companyRepository;
    private final JobRepository jobRepository;
    private final JobApplicationRepository jobApplicationRepository;


    public CompanyDashboardServiceImpl(
            CompanyRepository companyRepository,
            JobRepository jobRepository,
            JobApplicationRepository jobApplicationRepository) {

        this.companyRepository = companyRepository;
        this.jobRepository = jobRepository;
        this.jobApplicationRepository = jobApplicationRepository;
    }


    @Override
    public CompanyDashboardResponse getDashboard(Long companyId) {


        Company company = companyRepository.findById(companyId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company not found"));


        CompanyResponse companyResponse = new CompanyResponse();

        companyResponse.setId(company.getId());
        companyResponse.setCompanyName(company.getCompanyName());
        companyResponse.setEmail(company.getUser().getEmail());
        companyResponse.setWebsite(company.getWebsite());
        companyResponse.setLocation(company.getLocation());


        // Get jobs posted by company
        Company companyEntity = companyRepository.findById(companyId)
        .orElseThrow(() ->
                new ResourceNotFoundException("Company not found"));

        List<Job> jobs =
        jobRepository.findByCompany(companyEntity);


        List<JobResponse> jobResponses = new ArrayList<>();

        List<JobApplicationResponse> applicationResponses =
                new ArrayList<>();


        int totalApplications = 0;


        for (Job job : jobs) {


            JobResponse jobResponse = new JobResponse();

            jobResponse.setId(job.getId());
            jobResponse.setJobTitle(job.getTitle());
            jobResponse.setDescription(job.getDescription());
            jobResponse.setLocation(job.getLocation());
            jobResponse.setSalary(job.getSalary());
            jobResponse.setRequiredSkills(job.getRequiredSkills());


            jobResponses.add(jobResponse);



            List<JobApplication> applications =
                    jobApplicationRepository.findByJob(job);



            totalApplications += applications.size();



            for (JobApplication application : applications) {


                JobApplicationResponse response =
                        new JobApplicationResponse();


                response.setId(application.getId());


                // Student id from new relation
                response.setStudentId(
                        application.getStudent().getId()
                );


                // Job id from new relation
                response.setJobId(
                        application.getJob().getId()
                );


                response.setApplicationStatus(
                        application.getStatus()
                );


                applicationResponses.add(response);
            }
        }

        CompanyDashboardResponse dashboard =
                new CompanyDashboardResponse();


        dashboard.setCompany(companyResponse);

        dashboard.setJobs(jobResponses);

        dashboard.setApplications(applicationResponses);

        dashboard.setTotalJobs(jobResponses.size());

        dashboard.setTotalApplications(totalApplications);

        return dashboard;
    }
}