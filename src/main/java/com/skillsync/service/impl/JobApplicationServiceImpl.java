package com.skillsync.service.impl;

import com.skillsync.dto.JobApplicationRequest;
import com.skillsync.dto.JobApplicationResponse;
import com.skillsync.entity.JobApplication;
import com.skillsync.repository.JobApplicationRepository;
import com.skillsync.service.JobApplicationService;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobApplicationServiceImpl
        implements JobApplicationService {

    private final JobApplicationRepository repository;

    public JobApplicationServiceImpl(
            JobApplicationRepository repository) {

        this.repository = repository;
    }

    @Override
    public JobApplicationResponse applyJob(
            JobApplicationRequest request) {

        JobApplication application = new JobApplication();

        application.setStudentId(request.getStudentId());
        application.setJobId(request.getJobId());
        application.setApplicationStatus("Applied");

        JobApplication saved = repository.save(application);

        return convertToResponse(saved);
    }

    @Override
    public List<JobApplicationResponse> getApplicationsByStudent(
            Long studentId) {

        return repository.findByStudentId(studentId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<JobApplicationResponse> getApplicationsByJob(
            Long jobId) {

        return repository.findByJobId(jobId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    private JobApplicationResponse convertToResponse(
            JobApplication application) {

        JobApplicationResponse response =
                new JobApplicationResponse();

        response.setId(application.getId());
        response.setStudentId(application.getStudentId());
        response.setJobId(application.getJobId());
        response.setApplicationStatus(application.getApplicationStatus());

        return response;
    }
}
