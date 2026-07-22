package com.skillsync.service;

import com.skillsync.dto.JobApplicationRequest;
import com.skillsync.dto.JobApplicationResponse;

import java.util.List;

public interface JobApplicationService {

    JobApplicationResponse applyJob(JobApplicationRequest request);

    List<JobApplicationResponse> getApplicationsByStudent(Long studentId);

    List<JobApplicationResponse> getApplicationsByJob(Long jobId);

    // Used by Student Dashboard
    List<JobApplicationResponse> getApplicationsByStudentId(Long studentId);
}