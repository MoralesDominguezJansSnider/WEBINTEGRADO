package com.ucv.domain.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class AssignStaffDTO {
    private Long id;
    private Long incidentId;
    private LocalDateTime registeredDate;
    private String assignedUser;
    private Long userId;
    private LocalDate dateSolution;
    private String status;
    private String description;
    private Long reportId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(Long v) {
        this.incidentId = v;
    }

    public LocalDateTime getRegisteredDate() {
        return registeredDate;
    }

    public void setRegisteredDate(LocalDateTime v) {
        this.registeredDate = v;
    }

    public String getAssignedUser() {
        return assignedUser;
    }

    public void setAssignedUser(String v) {
        this.assignedUser = v;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long v) {
        this.userId = v;
    }

    public LocalDate getDateSolution() {
        return dateSolution;
    }

    public void setDateSolution(LocalDate v) {
        this.dateSolution = v;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String v) {
        this.status = v;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String v) {
        this.description = v;
    }

    public Long getReportId() {
        return reportId;
    }

    public void setReportId(Long v) {
        this.reportId = v;
    }
}
