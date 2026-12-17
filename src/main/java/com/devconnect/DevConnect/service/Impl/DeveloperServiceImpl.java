package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.dto.developer.PatchDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.UpdateDeveloperRequestDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    @Override
    public List<DeveloperResponseDTO> getAllDevelopers() {
        return developerRepository.findAll().stream()
                .map(DeveloperResponseDTO::from)
                .toList();
    }

    @Override
    public Optional<DeveloperResponseDTO> getDeveloperById(Long developerId) {
        return developerRepository.findById(developerId)
                .map(DeveloperResponseDTO::from);
    }

    @Override
    public List<DeveloperResponseDTO> getDevelopersBySkill(String skill) {
        return developerRepository.getDeveloperBySkill(skill).stream()
                .map(DeveloperResponseDTO::from)
                .toList();
    }

    @Override
    @Transactional
    public DeveloperResponseDTO createDeveloper(
            CreateDeveloperRequestDTO createDeveloperRequestDTO
    ) {

        if(developerRepository.existsByEmailOrPhoneNumber(
                createDeveloperRequestDTO.getEmail(), createDeveloperRequestDTO.getPhoneNumber())) {
            return null;
        }

        Developer newDeveloper = new Developer();
        newDeveloper.setName(createDeveloperRequestDTO.getName());
        newDeveloper.setEmail(createDeveloperRequestDTO.getEmail());
        newDeveloper.setPhoneNumber(createDeveloperRequestDTO.getPhoneNumber());
        newDeveloper.setBio(createDeveloperRequestDTO.getBio());
        newDeveloper.setLinkedInURL(createDeveloperRequestDTO.getLinkedInUrl());
        newDeveloper.setGitHubURL(createDeveloperRequestDTO.getGithubUrl());
        newDeveloper.setYearsOfExperience(createDeveloperRequestDTO.getYearsOfExperience());



        Developer savedDeveloper = developerRepository.save(newDeveloper);

        return DeveloperResponseDTO.from(savedDeveloper);
    }

    @Override
    @Transactional
    public DeveloperResponseDTO replaceDeveloper(Long id, UpdateDeveloperRequestDTO request) {
        Optional<Developer> existing = developerRepository.findById(id);
        if (existing.isEmpty()) {
            return null;
        }

        Optional<Developer> emailOwner = developerRepository.findByEmail(request.getEmail());
        if (emailOwner.isPresent() && !emailOwner.get().getDeveloperId().equals(id)) {
            return null;
        }
        if (developerRepository.existsByPhoneNumber(request.getPhoneNumber())
                && !request.getPhoneNumber().equals(existing.get().getPhoneNumber())) {
            return null;
        }

        Developer developer = existing.get();
        developer.setName(request.getName());
        developer.setEmail(request.getEmail());
        developer.setPhoneNumber(request.getPhoneNumber());
        developer.setBio(request.getBio());
        developer.setLinkedInURL(request.getLinkedInUrl());
        developer.setGitHubURL(request.getGithubUrl());
        developer.setYearsOfExperience(request.getYearsOfExperience());
        return DeveloperResponseDTO.from(developerRepository.save(developer));
    }

    @Override
    @Transactional
    public DeveloperResponseDTO updateDeveloper(Long id, PatchDeveloperRequestDTO request) {
        Optional<Developer> existing = developerRepository.findById(id);
        if (existing.isEmpty()) {
            return null;
        }

        Developer developer = existing.get();
        if (request.getName() != null) developer.setName(request.getName());
        if (request.getEmail() != null) {
            Optional<Developer> emailOwner = developerRepository.findByEmail(request.getEmail());
            if (emailOwner.isPresent() && !emailOwner.get().getDeveloperId().equals(id)) {
                return null;
            }
            developer.setEmail(request.getEmail());
        }
        if (request.getPhoneNumber() != null) {
            if (developerRepository.existsByPhoneNumber(request.getPhoneNumber())
                    && !request.getPhoneNumber().equals(developer.getPhoneNumber())) {
                return null;
            }
            developer.setPhoneNumber(request.getPhoneNumber());
        }
        if (request.getBio() != null) developer.setBio(request.getBio());
        if (request.getGithubUrl() != null) developer.setGitHubURL(request.getGithubUrl());
        if (request.getLinkedInUrl() != null) developer.setLinkedInURL(request.getLinkedInUrl());
        if (request.getYearsOfExperience() != null) developer.setYearsOfExperience(request.getYearsOfExperience());
        return DeveloperResponseDTO.from(developerRepository.save(developer));
    }

}
