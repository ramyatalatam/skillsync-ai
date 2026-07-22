package com.skillsync.service.impl;

import com.skillsync.dto.JobApplicationRequest;
import com.skillsync.dto.JobApplicationResponse;
import com.skillsync.entity.JobApplication;
import com.skillsync.repository.JobApplicationRepository;
import com.skillsync.service.JobApplicationService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;

    public JobApplicationServiceImpl(JobApplicationRepository jobApplicationRepository) {
        this.jobApplicationRepository = jobApplicationRepository;
    }

    @Override
    public JobApplicationResponse applyJob(JobApplicationRequest request) {

        JobApplication application = new JobApplication();

        application.setStudentId(request.getStudentId());
        application.setJobId(request.getJobId());
        application.setApplicationStatus("Applied");

        JobApplication saved = jobApplicationRepository.save(application);

        JobApplicationResponse response = new JobApplicationResponse();

        response.setId(saved.getId());
        response.setStudentId(saved.getStudentId());
        response.setJobId(saved.getJobId());
        response.setApplicationStatus(saved.getApplicationStatus());

        return response;
    }

    @Override
    public List<JobApplicationResponse> getApplicationsByStudent(Long studentId) {
        return convertToResponse(
                jobApplicationRepository.findByStudentId(studentId));
    }

    @Override
    public List<JobApplicationResponse> getApplicationsByStudentId(Long studentId) {
        return convertToResponse(
                jobApplicationRepository.findByStudentId(studentId));
    }

    @Override
    public List<JobApplicationResponse> getApplicationsByJob(Long jobId) {
        return convertToResponse(
                jobApplicationRepository.findByJobId(jobId));
    }

    private List<JobApplicationResponse> convertToResponse(List<JobApplication> applications) {

        List<JobApplicationResponse> responses = new ArrayList<>();

        for (JobApplication application : applications) {

            JobApplicationResponse response = new JobApplicationResponse();

            response.setId(application.getId());
            response.setStudentId(application.getStudentId());
            response.setJobId(application.getJobId());
            response.setApplicationStatus(application.getApplicationStatus());

            responses.add(response);
        }

        return responses;
    }
}