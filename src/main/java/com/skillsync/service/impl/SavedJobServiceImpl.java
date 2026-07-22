package com.skillsync.service.impl;

import com.skillsync.dto.SavedJobRequest;
import com.skillsync.dto.SavedJobResponse;
import com.skillsync.entity.SavedJob;
import com.skillsync.repository.SavedJobRepository;
import com.skillsync.service.SavedJobService;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SavedJobServiceImpl implements SavedJobService {

    private final SavedJobRepository savedJobRepository;

    public SavedJobServiceImpl(SavedJobRepository savedJobRepository) {
        this.savedJobRepository = savedJobRepository;
    }

    @Override
    public SavedJobResponse saveJob(SavedJobRequest request) {

        SavedJob savedJob = new SavedJob();

        savedJob.setStudentId(request.getStudentId());
        savedJob.setJobId(request.getJobId());

        SavedJob saved = savedJobRepository.save(savedJob);

        SavedJobResponse response = new SavedJobResponse();

        response.setId(saved.getId());
        response.setStudentId(saved.getStudentId());
        response.setJobId(saved.getJobId());

        return response;
    }

    @Override
    public List<SavedJobResponse> getSavedJobs(Long studentId) {

        List<SavedJob> jobs = savedJobRepository.findByStudentId(studentId);

        List<SavedJobResponse> responses = new ArrayList<>();

        for (SavedJob job : jobs) {

            SavedJobResponse response = new SavedJobResponse();

            response.setId(job.getId());
            response.setStudentId(job.getStudentId());
            response.setJobId(job.getJobId());

            responses.add(response);
        }

        return responses;
    }
}