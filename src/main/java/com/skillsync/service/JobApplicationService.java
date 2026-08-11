package com.skillsync.service;

import com.skillsync.entity.Job;
import com.skillsync.entity.JobApplication;
import com.skillsync.entity.Student;

import java.util.List;

public interface JobApplicationService {

    // Apply for a Job
    JobApplication apply(JobApplication application);

    // Get all applications of a student
    List<JobApplication> getApplicationsByStudent(Student student);

    // Get all applications for a job
    List<JobApplication> getApplicationsByJob(Job job);

    // Get all applications by Student ID or User ID
    List<JobApplication> getApplicationsByStudentId(Long studentId);

    // Get all applications by Job ID
    List<JobApplication> getApplicationsByJobId(Long jobId);

    // Get all applications
    List<JobApplication> getAllApplications();

}