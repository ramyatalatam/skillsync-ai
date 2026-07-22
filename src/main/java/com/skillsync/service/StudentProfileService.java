package com.skillsync.service;

import com.skillsync.dto.StudentProfileRequest;
import com.skillsync.dto.StudentProfileResponse;

public interface StudentProfileService {

    StudentProfileResponse createProfile(StudentProfileRequest request);

    StudentProfileResponse getProfileByUserId(Long userId);
}