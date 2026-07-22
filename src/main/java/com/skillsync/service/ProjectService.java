package com.skillsync.service;

import com.skillsync.dto.ProjectRequest;
import com.skillsync.dto.ProjectResponse;

import java.util.List;

public interface ProjectService {

    ProjectResponse addProject(ProjectRequest request);

    List<ProjectResponse> getProjectsByUserId(Long userId);

}