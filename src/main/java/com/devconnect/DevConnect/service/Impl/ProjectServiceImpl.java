package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Override
    public Project getProjectById(Long id) {
        return projectRepository.findById(id).orElse(null);
    }

    @Override
    public List<Project> getProjectsBySkill(String skill) {
        return projectRepository.findBySkillName(skill);
    }

    @Override
    public List<Project> getProjectsByDeveloperId(Long id) {
        return projectRepository.findByDeveloperId(id);
    }

    @Override
    public Project createProject(Project project) {
        project.setProjectId(null);
        return projectRepository.save(project);
    }

    @Override
    public Project replaceProject(Long id, Project project) {
        return projectRepository.findById(id).map(existing -> {
            existing.setProjectTitle(project.getProjectTitle());
            existing.setDescription(project.getDescription());
            existing.setOwner(project.getOwner());
            existing.setGithubUrl(project.getGithubUrl());
            if (project.getTechStack() != null) {
                existing.setTechStack(project.getTechStack());
            }
            return projectRepository.save(existing);
        }).orElse(null);
    }

    @Override
    public Project updateProject(Long id, Map<String, Object> updatedValues) {
        return projectRepository.findById(id).map(existing -> {
            if (updatedValues.containsKey("projectTitle")) {
                existing.setProjectTitle((String) updatedValues.get("projectTitle"));
            }
            if (updatedValues.containsKey("description")) {
                existing.setDescription((String) updatedValues.get("description"));
            }
            if (updatedValues.containsKey("githubUrl")) {
                existing.setGithubUrl((String) updatedValues.get("githubUrl"));
            }
            return projectRepository.save(existing);
        }).orElse(null);
    }
}
