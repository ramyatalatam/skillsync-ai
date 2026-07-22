package com.skillsync.service;

import com.skillsync.dto.ProjectRequest;
import com.skillsync.dto.ProjectResponse;

import java.util.List;

public interface ProjectService {

    ProjectResponse createProject(ProjectRequest request);

    List<ProjectResponse> getProjectsByUser(Long userId);

}