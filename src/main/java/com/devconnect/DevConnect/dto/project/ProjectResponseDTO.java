package com.devconnect.DevConnect.dto.project;

import com.devconnect.DevConnect.model.Project;
import java.time.LocalDateTime;
import java.util.List;

public class ProjectResponseDTO {
    private Long id;
    private String projectTitle;
    private String description;
    private Long ownerId;
    private String githubUrl;
    private List<String> techStack;
    private LocalDateTime createdAt;

    public static ProjectResponseDTO from(Project project) {
        ProjectResponseDTO dto = new ProjectResponseDTO();
        dto.id = project.getProjectId();
        dto.projectTitle = project.getProjectTitle();
        dto.description = project.getDescription();
        dto.ownerId = project.getOwner() == null ? null : project.getOwner().getDeveloperId();
        dto.githubUrl = project.getGithubUrl();
        dto.techStack = project.getTechStack() == null ? List.of() :
                project.getTechStack().stream().map(skill -> skill.getName()).distinct().sorted().toList();
        dto.createdAt = project.getCreatedAt();
        return dto;
    }

    public Long getId() { return id; }
    public String getProjectTitle() { return projectTitle; }
    public String getDescription() { return description; }
    public Long getOwnerId() { return ownerId; }
    public String getGithubUrl() { return githubUrl; }
    public List<String> getTechStack() { return techStack; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}