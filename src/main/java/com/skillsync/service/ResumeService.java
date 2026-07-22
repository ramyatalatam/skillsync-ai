package com.skillsync.service;

import com.skillsync.dto.ResumeRequest;
import com.skillsync.dto.ResumeResponse;

import java.util.List;

public interface ResumeService {

    ResumeResponse uploadResume(ResumeRequest request);

    List<ResumeResponse> getResumesByUserId(Long userId);

}