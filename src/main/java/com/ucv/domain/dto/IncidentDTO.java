package com.ucv.domain.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class IncidentDTO {
    private Long id;
    private String problem;
    private String priority;
    private String status;
    private LocalDateTime registeredDate;
    private LocalDate solutionDate;
    private Long deparmentId;
    private Long categoryId;
    private Long userId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProblem() {
        return problem;
    }

    public void setProblem(String v) {
        this.problem = v;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String v) {
        this.priority = v;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String v) {
        this.status = v;
    }

    public LocalDateTime getRegisteredDate() {
        return registeredDate;
    }

    public void setRegisteredDate(LocalDateTime v) {
        this.registeredDate = v;
    }

    public LocalDate getSolutionDate() {
        return solutionDate;
    }

    public void setSolutionDate(LocalDate v) {
        this.solutionDate = v;
    }

    public Long getDeparmentId() {
        return deparmentId;
    }

    public void setDeparmentId(Long v) {
        this.deparmentId = v;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long v) {
        this.categoryId = v;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long v) {
        this.userId = v;
    }
}
