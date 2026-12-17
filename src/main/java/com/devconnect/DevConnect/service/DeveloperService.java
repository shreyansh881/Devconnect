package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.dto.developer.PatchDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.UpdateDeveloperRequestDTO;
import com.devconnect.DevConnect.model.Developer;

import java.util.List;
import java.util.Optional;

public interface DeveloperService {
    public List<DeveloperResponseDTO> getAllDevelopers();


    public Optional<DeveloperResponseDTO> getDeveloperById(Long developerId);

    public List<DeveloperResponseDTO> getDevelopersBySkill(String skill);

    public DeveloperResponseDTO createDeveloper(
            CreateDeveloperRequestDTO createDeveloperRequestDTO);

    public DeveloperResponseDTO replaceDeveloper(Long id, UpdateDeveloperRequestDTO request);

    public DeveloperResponseDTO updateDeveloper(Long id, PatchDeveloperRequestDTO request);




}
