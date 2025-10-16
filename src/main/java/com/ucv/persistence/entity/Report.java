package com.ucv.persistence.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Report es el lado propietario de la relación (coincide con mappedBy en
    // AssignStaff)
    @OneToOne
    private AssignStaff assignStaff;

    private String actions;
    private String status;
    private LocalDate resolutionDate;

    @ManyToOne
    private User user;

    private String descripcion;

    public Report() {
    }

    public Report(Long id, AssignStaff assignStaff, String actions, String status,
            LocalDate resolutionDate, User user, String descripcion) {
        this.id = id;
        this.assignStaff = assignStaff;
        this.actions = actions;
        this.status = status;
        this.resolutionDate = resolutionDate;
        this.user = user;
        this.descripcion = descripcion;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public AssignStaff getAssignStaff() {
        return assignStaff;
    }

    public void setAssignStaff(AssignStaff assignStaff) {
        this.assignStaff = assignStaff;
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}