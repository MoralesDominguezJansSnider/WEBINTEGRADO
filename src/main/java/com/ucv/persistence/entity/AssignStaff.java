package com.ucv.persistence.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class AssignStaff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Incident incident;

    private LocalDateTime registeredDate;
    private String assignedUser;

    @ManyToOne
    private User user;

    private LocalDate dateSolution;
    private String status;
    private String description;

    @OneToOne(mappedBy = "assignStaff", cascade = CascadeType.ALL)
    @JsonIgnore
    private Report report;

    // JPA necesita constructor vacío
    public AssignStaff() {
    }

    public AssignStaff(Long id, Incident incident, LocalDateTime registeredDate, String assignedUser, User user,
            LocalDate dateSolution, String status, String description, Report report) {
        this.id = id;
        this.incident = incident;
        this.registeredDate = registeredDate;
        this.assignedUser = assignedUser;
        this.user = user;
        this.dateSolution = dateSolution;
        this.status = status;
        this.description = description;
        this.report = report;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Incident getIncident() {
        return incident;
    }

    public void setIncident(Incident incident) {
        this.incident = incident;
    }

    public LocalDateTime getRegisteredDate() {
        return registeredDate;
    }

    public void setRegisteredDate(LocalDateTime registeredDate) {
        this.registeredDate = registeredDate;
    }

    public String getAssignedUser() {
        return assignedUser;
    }

    public void setAssignedUser(String assignedUser) {
        this.assignedUser = assignedUser;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDate getDateSolution() {
        return dateSolution;
    }

    public void setDateSolution(LocalDate dateSolution) {
        this.dateSolution = dateSolution;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Report getReport() {
        return report;
    }

    public void setReport(Report report) {
        this.report = report;
    }
}