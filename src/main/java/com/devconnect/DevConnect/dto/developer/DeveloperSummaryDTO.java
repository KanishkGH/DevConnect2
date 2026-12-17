package com.devconnect.DevConnect.dto.developer;

import java.util.List;

public class DeveloperSummaryDTO {

    private final Long id;
    private final String name;
    private final Double yearsOfExperience;
    private final List<Long> skillIds;

    public DeveloperSummaryDTO(Long id, String name, Double yearsOfExperience, List<Long> skillIds) {
        this.id = id;
        this.name = name;
        this.yearsOfExperience = yearsOfExperience;
        this.skillIds = skillIds;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public List<Long> getSkillIds() {
        return skillIds;
    }
}
