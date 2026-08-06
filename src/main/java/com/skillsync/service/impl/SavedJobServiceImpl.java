package com.skillsync.service.impl;

import com.skillsync.entity.SavedJob;
import com.skillsync.repository.SavedJobRepository;
import com.skillsync.service.SavedJobService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SavedJobServiceImpl implements SavedJobService {

    private final SavedJobRepository repository;

    public SavedJobServiceImpl(SavedJobRepository repository) {
        this.repository = repository;
    }

    @Override
    public SavedJob saveJob(SavedJob savedJob) {

        return repository.save(savedJob);
    }

    @Override
    public List<SavedJob> getSavedJobs(Long userId) {

        return repository.findByUserId(userId);
    }

    @Override
    public void deleteSavedJob(Long id) {

        repository.deleteById(id);
    }
}