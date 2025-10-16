package com.ucv.domain.dto;

import java.time.LocalDateTime;

public class ReportDTO {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime createdAt;
    private Long incidentId;
    private Long userId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String v) {
        this.title = v;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String v) {
        this.description = v;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime v) {
        this.createdAt = v;
    }

    public Long getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(Long v) {
        this.incidentId = v;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long v) {
        this.userId = v;
    }
}
