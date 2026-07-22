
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

    private final ProjectRepository repository;

    public ProjectServiceImpl(ProjectRepository repository) {
        this.repository = repository;
    }

    @Override
    public ProjectResponse createProject(ProjectRequest request) {

        Project project = new Project();

        project.setUserId(request.getUserId());
        project.setProjectTitle(request.getProjectTitle());
        project.setDescription(request.getDescription());
        project.setTechnologies(request.getTechnologies());
        project.setGithubLink(request.getGithubLink());

        Project saved = repository.save(project);

        ProjectResponse response = new ProjectResponse();

        response.setId(saved.getId());
        response.setUserId(saved.getUserId());
        response.setProjectTitle(saved.getProjectTitle());
        response.setDescription(saved.getDescription());
        response.setTechnologies(saved.getTechnologies());
        response.setGithubLink(saved.getGithubLink());

        return response;
    }

    @Override
    public List<ProjectResponse> getProjectsByUser(Long userId) {

        List<Project> projects = repository.findByUserId(userId);

        List<ProjectResponse> responses = new ArrayList<>();

        for (Project p : projects) {

            ProjectResponse response = new ProjectResponse();

            response.setId(p.getId());
            response.setUserId(p.getUserId());
            response.setProjectTitle(p.getProjectTitle());
            response.setDescription(p.getDescription());
            response.setTechnologies(p.getTechnologies());
            response.setGithubLink(p.getGithubLink());

            responses.add(response);
        }

        return responses;
    }
}