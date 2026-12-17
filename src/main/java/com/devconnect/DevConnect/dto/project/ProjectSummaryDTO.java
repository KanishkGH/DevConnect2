package com.devconnect.DevConnect.dto.project;

public class ProjectSummaryDTO {

    private final Long projectId;
    private final String projectTitle;
    private final Long ownerId;
    private final String ownerName;
    private final int memberCount;

    public ProjectSummaryDTO(Long projectId, String projectTitle, Long ownerId, String ownerName, int memberCount) {
        this.projectId = projectId;
        this.projectTitle = projectTitle;
        this.ownerId = ownerId;
        this.ownerName = ownerName;
        this.memberCount = memberCount;
    }

    public Long getProjectId() {
        return projectId;
    }

    public String getProjectTitle() {
        return projectTitle;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public int getMemberCount() {
        return memberCount;
    }
}
