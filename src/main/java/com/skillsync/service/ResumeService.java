package com.skillsync.service;

import com.skillsync.dto.ResumeRequest;
import com.skillsync.dto.ResumeResponse;

public interface ResumeService {

    ResumeResponse uploadResume(ResumeRequest request);

    ResumeResponse getResumeByStudentId(Long studentId);

}