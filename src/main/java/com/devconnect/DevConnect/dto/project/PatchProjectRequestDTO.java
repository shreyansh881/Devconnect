package com.devconnect.DevConnect.dto.project;

import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;
import java.util.List;

/**
 * PATCH contract. Omitted fields and fields explicitly set to null are ignored;
 * the existing project value remains unchanged.
 */
public class PatchProjectRequestDTO {
    @Size(max = 150)
    private String projectTitle;
    @Size(max = 2000)
    private String description;
    private Long ownerId;
    @URL
    private String githubUrl;
    private List<Long> techStackIds;

    public String getProjectTitle() { return projectTitle; }
    public void setProjectTitle(String projectTitle) { this.projectTitle = projectTitle; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
    public String getGithubUrl() { return githubUrl; }
    public void setGithubUrl(String githubUrl) { this.githubUrl = githubUrl; }
    public List<Long> getTechStackIds() { return techStackIds; }
    public void setTechStackIds(List<Long> techStackIds) { this.techStackIds = techStackIds; }
}