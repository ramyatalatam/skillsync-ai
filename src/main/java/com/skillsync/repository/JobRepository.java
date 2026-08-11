package com.skillsync.repository;

import com.skillsync.entity.Company;
import com.skillsync.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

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

    // Partial location match (case-insensitive)
    List<Job> findByLocationContainingIgnoreCase(String location);

    // Combined search: all filters optional, active jobs only
    @Query("SELECT j FROM Job j WHERE j.active = true " +
           "AND (:title IS NULL OR LOWER(j.title) LIKE LOWER(CONCAT('%', :title, '%'))) " +
           "AND (:location IS NULL OR LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%'))) " +
           "AND (:skill IS NULL OR LOWER(j.requiredSkills) LIKE LOWER(CONCAT('%', :skill, '%')))")
    List<Job> searchJobs(@Param("title") String title,
                         @Param("location") String location,
                         @Param("skill") String skill);
}