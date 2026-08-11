package com.skillsync.service.impl;

import com.skillsync.entity.Job;
import com.skillsync.repository.JobRepository;
import com.skillsync.service.JobService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class JobServiceImpl implements JobService {

    private final JobRepository repository;

    public JobServiceImpl(JobRepository repository) {
        this.repository = repository;
    }

    @Override
    public Job save(Job job) {

        // Set defaults for a new job
        if (job.getPostedDate() == null) {
            job.setPostedDate(LocalDate.now());
        }

        if (job.getActive() == null) {
            job.setActive(true);
        }

        return repository.save(job);
    }

    @Override
    public List<Job> getAllJobs() {
        return repository.findAll();
    }

    @Override
    public Job getJob(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Job not found with id : " + id));
    }

    @Override
    public void delete(Long id) {

        Job job = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Job not found with id : " + id));

        repository.delete(job);
    }

    // --------------------------
    // Advanced Features
    // --------------------------

    public List<Job> getActiveJobs() {
        return repository.findByActiveTrue();
    }

    public List<Job> searchByLocation(String location) {
        return repository.findByLocationIgnoreCase(location);
    }

    public List<Job> searchByTitle(String title) {
        return repository.findByTitleContainingIgnoreCase(title);
    }

    public List<Job> searchBySkill(String skill) {
        return repository.findByRequiredSkillsContainingIgnoreCase(skill);
    }
}