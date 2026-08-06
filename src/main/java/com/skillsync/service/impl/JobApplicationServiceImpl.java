package com.skillsync.service.impl;

import com.skillsync.entity.JobApplication;
import com.skillsync.repository.JobApplicationRepository;
import com.skillsync.service.JobApplicationService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {

    private final JobApplicationRepository repository;

    public JobApplicationServiceImpl(JobApplicationRepository repository) {
        this.repository = repository;
    }

    @Override
    public JobApplication apply(JobApplication application) {

        application.setStatus("Applied");

        return repository.save(application);
    }

    @Override
    public List<JobApplication> getApplicationsByUser(Long userId) {

        return repository.findByUserId(userId);
    }

    @Override
    public List<JobApplication> getAllApplications() {

        return repository.findAll();
    }
}