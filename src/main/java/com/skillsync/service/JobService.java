package com.skillsync.service;

import com.skillsync.dto.JobRequest;
import com.skillsync.dto.JobResponse;

import java.util.List;

public interface JobService {

    JobResponse createJob(JobRequest request);

    List<JobResponse> getAllJobs();

    List<JobResponse> getJobsByCompany(Long companyId);

}