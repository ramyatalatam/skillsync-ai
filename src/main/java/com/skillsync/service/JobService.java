package com.skillsync.service;

import com.skillsync.entity.Job;

import java.util.List;

public interface JobService {

    Job save(Job job);

    List<Job> getAllJobs();

    Job getJob(Long id);

    void delete(Long id);
}