package com.skillsync.service;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

public interface ResumeService {

    String uploadResume(Long userId, MultipartFile file);

    Resource downloadResume(Long userId);

}