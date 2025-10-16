package com.ucv.domain.dto;

import java.time.LocalDate;

public class CategoryDTO {
    private Long id;
    private String type;
    private String prioritylevel;
    private String category;
    private String description;
    private String actions;
    private String status;
    private LocalDate resolutionDate;
    private Long userId;
    private String descripcion;
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public String getPrioritylevel() {
        return prioritylevel;
    }
    public void setPrioritylevel(String prioritylevel) {
        this.prioritylevel = prioritylevel;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getActions() {
        return actions;
    }
    public void setActions(String actions) {
        this.actions = actions;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public LocalDate getResolutionDate() {
        return resolutionDate;
    }
    public void setResolutionDate(LocalDate resolutionDate) {
        this.resolutionDate = resolutionDate;
    }
    public Long getUserId() {
        return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

   
}
