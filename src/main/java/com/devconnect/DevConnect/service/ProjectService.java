package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.project.*;

import java.util.List;

public interface ProjectService {

    List<ProjectSummaryDTO> getAllProjects();

    ProjectResponseDTO getProjectById(Long id);

    List<ProjectSummaryDTO> getProjectsBySkill(String skill);

    List<ProjectSummaryDTO> getProjectsByDeveloperId(Long id);

    ProjectResponseDTO createProject(CreateProjectRequestDTO request);

    ProjectResponseDTO replaceProject(Long id, ReplaceProjectRequestDTO request);

    ProjectResponseDTO updateProject(Long id, UpdateProjectRequestDTO request);
}
