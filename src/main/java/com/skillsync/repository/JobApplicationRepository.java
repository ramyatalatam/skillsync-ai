package com.skillsync.repository;

import com.skillsync.entity.Job;
import com.skillsync.entity.JobApplication;
import com.skillsync.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JobApplicationRepository
        extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByStudent(Student student);

    List<JobApplication> findByJob(Job job);

    List<JobApplication> findByStatus(String status);

    Optional<JobApplication> findByStudentAndJob(Student student, Job job);

    long countByStudent(Student student);

    long countByJob(Job job);
}