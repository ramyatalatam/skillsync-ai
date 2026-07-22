package com.skillsync.service.impl;

import com.skillsync.dto.ProjectRequest;
import com.skillsync.dto.ProjectResponse;
import com.skillsync.entity.Project;
import com.skillsync.repository.ProjectRepository;
import com.skillsync.service.ProjectService;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    public ProjectResponse addProject(ProjectRequest request) {

        Project project = new Project();

        project.setUserId(request.getUserId());
        project.setProjectTitle(request.getProjectTitle());
        project.setDescription(request.getDescription());
        project.setGithubLink(request.getGithubLink());

        Project savedProject = projectRepository.save(project);

        ProjectResponse response = new ProjectResponse();

        response.setId(savedProject.getId());
        response.setUserId(savedProject.getUserId());
        response.setProjectTitle(savedProject.getProjectTitle());
        response.setDescription(savedProject.getDescription());
        response.setGithubLink(savedProject.getGithubLink());

        return response;
    }

    @Override
    public List<ProjectResponse> getProjectsByUserId(Long userId) {

        List<Project> projects = projectRepository.findByUserId(userId);

        List<ProjectResponse> responses = new ArrayList<>();

        for (Project project : projects) {

            ProjectResponse response = new ProjectResponse();

            response.setId(project.getId());
            response.setUserId(project.getUserId());
            response.setProjectTitle(project.getProjectTitle());
            response.setDescription(project.getDescription());
            response.setGithubLink(project.getGithubLink());

            responses.add(response);
        }

        return responses;
    }
}