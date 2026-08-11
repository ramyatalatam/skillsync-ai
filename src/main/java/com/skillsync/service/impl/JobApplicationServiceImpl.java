package com.skillsync.service.impl;

import com.skillsync.entity.Job;
import com.skillsync.entity.JobApplication;
import com.skillsync.entity.Student;
import com.skillsync.entity.User;
import com.skillsync.repository.JobApplicationRepository;
import com.skillsync.repository.JobRepository;
import com.skillsync.repository.StudentRepository;
import com.skillsync.repository.UserRepository;
import com.skillsync.service.JobApplicationService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {

    private final JobApplicationRepository repository;
    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final JobRepository jobRepository;

    public JobApplicationServiceImpl(
            JobApplicationRepository repository,
            StudentRepository studentRepository,
            UserRepository userRepository,
            JobRepository jobRepository) {

        this.repository = repository;
        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
    }

    @Override
    public JobApplication apply(JobApplication application) {

        if (repository.findByStudentAndJob(
                application.getStudent(),
                application.getJob()).isPresent()) {

            throw new RuntimeException("You have already applied for this job.");
        }

        application.setAppliedDate(LocalDate.now());
        application.setStatus("Applied");

        return repository.save(application);
    }

    @Override
    public List<JobApplication> getApplicationsByStudent(Student student) {
        return repository.findByStudent(student);
    }

    @Override
    public List<JobApplication> getApplicationsByJob(Job job) {
        return repository.findByJob(job);
    }

    @Override
    public List<JobApplication> getApplicationsByStudentId(Long studentId) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        if (studentOpt.isEmpty()) {
            Optional<User> userOpt = userRepository.findById(studentId);
            if (userOpt.isPresent()) {
                studentOpt = studentRepository.findByUser(userOpt.get());
            }
        }
        if (studentOpt.isEmpty()) {
            return List.of();
        }
        return repository.findByStudent(studentOpt.get());
    }

    @Override
    public List<JobApplication> getApplicationsByJobId(Long jobId) {
        Optional<Job> jobOpt = jobRepository.findById(jobId);
        if (jobOpt.isEmpty()) {
            return List.of();
        }
        return repository.findByJob(jobOpt.get());
    }

    @Override
    public List<JobApplication> getAllApplications() {
        return repository.findAll();
    }
}