package com.skillsync.repository;

import com.skillsync.entity.Company;
import com.skillsync.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {

    // Get all jobs posted by a company
    List<Job> findByCompany(Company company);

    // Search jobs by location
    List<Job> findByLocationIgnoreCase(String location);

    // Search jobs by title
    List<Job> findByTitleContainingIgnoreCase(String title);

    // Search jobs by required skills
    List<Job> findByRequiredSkillsContainingIgnoreCase(String skill);

    // Get only active jobs
    List<Job> findByActiveTrue();

    // Active jobs by company
    List<Job> findByCompanyAndActiveTrue(Company company);
}