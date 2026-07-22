package com.skillsync.service.impl;

import com.skillsync.dto.ResumeRequest;
import com.skillsync.dto.ResumeResponse;
import com.skillsync.entity.Resume;
import com.skillsync.exception.ResourceNotFoundException;
import com.skillsync.repository.ResumeRepository;
import com.skillsync.service.ResumeService;

import org.springframework.stereotype.Service;

@Service
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepository;

    public ResumeServiceImpl(ResumeRepository resumeRepository) {
        this.resumeRepository = resumeRepository;
    }

    @Override
    public ResumeResponse uploadResume(ResumeRequest request) {

        Resume resume = new Resume();

        resume.setStudentId(request.getStudentId());
        resume.setResumeUrl(request.getResumeUrl());

        Resume savedResume = resumeRepository.save(resume);

        ResumeResponse response = new ResumeResponse();

        response.setId(savedResume.getId());
        response.setStudentId(savedResume.getStudentId());
        response.setResumeUrl(savedResume.getResumeUrl());

        return response;
    }

    @Override
    public ResumeResponse getResumeByStudentId(Long studentId) {

        Resume resume = resumeRepository.findByStudentId(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Resume not found"));

        ResumeResponse response = new ResumeResponse();

        response.setId(resume.getId());
        response.setStudentId(resume.getStudentId());
        response.setResumeUrl(resume.getResumeUrl());

        return response;
    }
}