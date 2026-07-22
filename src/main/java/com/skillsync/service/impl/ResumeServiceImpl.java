package com.skillsync.service.impl;

import com.skillsync.dto.ResumeRequest;
import com.skillsync.dto.ResumeResponse;
import com.skillsync.entity.Resume;
import com.skillsync.repository.ResumeRepository;
import com.skillsync.service.ResumeService;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepository;

    public ResumeServiceImpl(ResumeRepository resumeRepository) {
        this.resumeRepository = resumeRepository;
    }

    @Override
    public ResumeResponse uploadResume(ResumeRequest request) {

        Resume resume = new Resume();

        resume.setUserId(request.getUserId());
        resume.setResumeName(request.getResumeName());
        resume.setResumeLink(request.getResumeLink());

        Resume savedResume = resumeRepository.save(resume);

        ResumeResponse response = new ResumeResponse();

        response.setId(savedResume.getId());
        response.setUserId(savedResume.getUserId());
        response.setResumeName(savedResume.getResumeName());
        response.setResumeLink(savedResume.getResumeLink());

        return response;
    }

    @Override
    public List<ResumeResponse> getResumesByUserId(Long userId) {

        List<Resume> resumes = resumeRepository.findByUserId(userId);

        List<ResumeResponse> responseList = new ArrayList<>();

        for (Resume resume : resumes) {

            ResumeResponse response = new ResumeResponse();

            response.setId(resume.getId());
            response.setUserId(resume.getUserId());
            response.setResumeName(resume.getResumeName());
            response.setResumeLink(resume.getResumeLink());

            responseList.add(response);
        }

        return responseList;
    }
}