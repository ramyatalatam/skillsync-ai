package com.skillsync.service.impl;

import com.skillsync.entity.Resume;
import com.skillsync.repository.ResumeRepository;
import com.skillsync.service.ResumeService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepository;

    public ResumeServiceImpl(ResumeRepository resumeRepository) {
        this.resumeRepository = resumeRepository;
    }

    @Override
    public String uploadResume(Long userId, MultipartFile file) {

        Resume resume = new Resume();

        resume.setUserId(userId);
        resume.setFileName(file.getOriginalFilename());
        resume.setFilePath("uploads/" + file.getOriginalFilename());

        resumeRepository.save(resume);

        return "Resume Uploaded Successfully";
    }
}