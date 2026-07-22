package com.skillsync.service.impl;

import com.skillsync.dto.JobRequest;
import com.skillsync.dto.JobResponse;
import com.skillsync.entity.Job;
import com.skillsync.repository.JobRepository;
import com.skillsync.service.JobService;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
    public JobResponse createJob(JobRequest request) {

        Job job = new Job();

        job.setCompanyId(request.getCompanyId());
        job.setJobTitle(request.getJobTitle());
        job.setDescription(request.getDescription());
        job.setLocation(request.getLocation());
        job.setSalary(request.getSalary());
        job.setRequiredSkills(request.getRequiredSkills());

        Job savedJob = jobRepository.save(job);

        JobResponse response = new JobResponse();

        response.setId(savedJob.getId());
        response.setCompanyId(savedJob.getCompanyId());
        response.setJobTitle(savedJob.getJobTitle());
        response.setDescription(savedJob.getDescription());
        response.setLocation(savedJob.getLocation());
        response.setSalary(savedJob.getSalary());
        response.setRequiredSkills(savedJob.getRequiredSkills());

        return response;
    }

    @Override
    public List<JobResponse> getAllJobs() {

        List<Job> jobs = jobRepository.findAll();

        List<JobResponse> responses = new ArrayList<>();

        for (Job job : jobs) {

            JobResponse response = new JobResponse();

            response.setId(job.getId());
            response.setCompanyId(job.getCompanyId());
            response.setJobTitle(job.getJobTitle());
            response.setDescription(job.getDescription());
            response.setLocation(job.getLocation());
            response.setSalary(job.getSalary());
            response.setRequiredSkills(job.getRequiredSkills());

            responses.add(response);
        }

        return responses;
    }

    @Override
    public List<JobResponse> getJobsByCompany(Long companyId) {

        List<Job> jobs = jobRepository.findByCompanyId(companyId);

        List<JobResponse> responses = new ArrayList<>();

        for (Job job : jobs) {

            JobResponse response = new JobResponse();

            response.setId(job.getId());
            response.setCompanyId(job.getCompanyId());
            response.setJobTitle(job.getJobTitle());
            response.setDescription(job.getDescription());
            response.setLocation(job.getLocation());
            response.setSalary(job.getSalary());
            response.setRequiredSkills(job.getRequiredSkills());

            responses.add(response);
        }

        return responses;
    }
}