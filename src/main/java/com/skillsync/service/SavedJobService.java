package com.skillsync.service;

import com.skillsync.dto.SavedJobRequest;
import com.skillsync.dto.SavedJobResponse;

import java.util.List;

public interface SavedJobService {

    SavedJobResponse saveJob(SavedJobRequest request);

    List<SavedJobResponse> getSavedJobs(Long studentId);

}