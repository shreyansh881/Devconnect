package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.project.CreateProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.PatchProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.dto.project.UpdateProjectRequestDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;
    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository,
                              DeveloperRepository developerRepository,
                              SkillRepository skillRepository) {
        this.projectRepository = projectRepository;
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    public List<ProjectResponseDTO> getAllProjects() {
        return projectRepository.findAll().stream().map(ProjectResponseDTO::from).toList();
    }

    @Override
    public ProjectResponseDTO getProjectById(Long id) {
        return projectRepository.findById(id).map(ProjectResponseDTO::from).orElse(null);
    }

    @Override
    public List<ProjectResponseDTO> getProjectsBySkill(String skill) {
        return projectRepository.findBySkillName(skill).stream().map(ProjectResponseDTO::from).toList();
    }

    @Override
    public List<ProjectResponseDTO> getProjectsByDeveloperId(Long id) {
        return projectRepository.findByDeveloperId(id).stream().map(ProjectResponseDTO::from).toList();
    }

    @Override
    @Transactional
    public ProjectResponseDTO createProject(CreateProjectRequestDTO request) {
        Optional<Developer> owner = developerRepository.findById(request.getOwnerId());
        if (owner.isEmpty()) return null;
        List<Skill> skills = resolveSkills(request.getTechStackIds());
        if (skills == null) return null;

        Project project = new Project();
        project.setProjectTitle(request.getProjectTitle());
        project.setDescription(request.getDescription());
        project.setOwner(owner.get());
        project.setGithubUrl(request.getGithubUrl());
        project.setTechStack(skills);
        return ProjectResponseDTO.from(projectRepository.save(project));
    }

    @Override
    @Transactional
    public ProjectResponseDTO replaceProject(Long id, UpdateProjectRequestDTO request) {
        return projectRepository.findById(id).map(existing -> {
            Optional<Developer> owner = developerRepository.findById(request.getOwnerId());
            if (owner.isEmpty()) return null;
            List<Skill> skills = resolveSkills(request.getTechStackIds());
            if (skills == null) return null;
            existing.setProjectTitle(request.getProjectTitle());
            existing.setDescription(request.getDescription());
            existing.setOwner(owner.get());
            existing.setGithubUrl(request.getGithubUrl());
            existing.setTechStack(skills);
            return ProjectResponseDTO.from(projectRepository.save(existing));
        }).orElse(null);
    }

    @Override
    @Transactional
    public ProjectResponseDTO updateProject(Long id, PatchProjectRequestDTO request) {
        return projectRepository.findById(id).map(existing -> {
            if (request.getProjectTitle() != null) existing.setProjectTitle(request.getProjectTitle());
            if (request.getDescription() != null) existing.setDescription(request.getDescription());
            if (request.getGithubUrl() != null) existing.setGithubUrl(request.getGithubUrl());
            if (request.getOwnerId() != null) {
                Optional<Developer> owner = developerRepository.findById(request.getOwnerId());
                if (owner.isEmpty()) return null;
                existing.setOwner(owner.get());
            }
            if (request.getTechStackIds() != null) {
                List<Skill> skills = resolveSkills(request.getTechStackIds());
                if (skills == null) return null;
                existing.setTechStack(skills);
            }
            return ProjectResponseDTO.from(projectRepository.save(existing));
        }).orElse(null);
    }

    private List<Skill> resolveSkills(List<Long> skillIds) {
        if (skillIds == null || skillIds.isEmpty()) return new ArrayList<>();
        List<Skill> skills = skillRepository.findAllById(skillIds);
        long distinctRequested = skillIds.stream().distinct().count();
        if (skills.size() != distinctRequested) return null;
        return skills;
    }
}
