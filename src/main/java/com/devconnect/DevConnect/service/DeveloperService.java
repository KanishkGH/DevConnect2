package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.developer.*;

import java.util.List;

public interface DeveloperService {

    List<DeveloperSummaryDTO> getAllDevelopers();

    DeveloperResponseDTO getDeveloperById(Long id);

    List<DeveloperSummaryDTO> getDevelopersBySkill(String skill);

    DeveloperResponseDTO createDeveloper(CreateDeveloperRequestDTO request);

    DeveloperResponseDTO replaceDeveloper(Long id, ReplaceDeveloperRequestDTO request);

    DeveloperResponseDTO updateDeveloper(Long id, UpdateDeveloperRequestDTO request);
}
