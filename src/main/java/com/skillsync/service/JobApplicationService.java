package com.skillsync.service;

import com.skillsync.entity.JobApplication;
import java.util.List;

public interface JobApplicationService {

    JobApplication apply(JobApplication application);

    List<JobApplication> getApplicationsByUser(Long userId);

    List<JobApplication> getAllApplications();
}