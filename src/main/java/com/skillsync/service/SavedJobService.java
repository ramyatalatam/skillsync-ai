package com.skillsync.service;

import com.skillsync.entity.SavedJob;

import java.util.List;

public interface SavedJobService {

    SavedJob saveJob(SavedJob savedJob);

    List<SavedJob> getSavedJobs(Long userId);

    void deleteSavedJob(Long id);
}