package com.ucv.persistence.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String registeredUser;
    private String description;

    private String area;
    private LocalDateTime registeredDate;
    private LocalDate incidenDate; // se mantiene el nombre original
    private String prioritylevel;

    @ManyToOne
    @JoinColumn(name = "deparment_id")
    private Deparment deparment;

    @ManyToOne
    private Category category;

    @ManyToOne
    private User user;

    @OneToMany(mappedBy = "incident", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<AssignStaff> assignStaff;

    public Incident() {
    }

    public Incident(Long id, String registeredUser, String description, String area, LocalDateTime registeredDate,
            LocalDate incidenDate, String prioritylevel, Deparment deparment, Category category, User user,
            List<AssignStaff> assignStaff) {
        this.id = id;
        this.registeredUser = registeredUser;
        this.description = description;
        this.area = area;
        this.registeredDate = registeredDate;
        this.incidenDate = incidenDate;
        this.prioritylevel = prioritylevel;
        this.deparment = deparment;
        this.category = category;
        this.user = user;
        this.assignStaff = assignStaff;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRegisteredUser() {
        return registeredUser;
    }

    public void setRegisteredUser(String registeredUser) {
        this.registeredUser = registeredUser;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public LocalDateTime getRegisteredDate() {
        return registeredDate;
    }

    public void setRegisteredDate(LocalDateTime registeredDate) {
        this.registeredDate = registeredDate;
    }

    public LocalDate getIncidenDate() {
        return incidenDate;
    }

    public void setIncidenDate(LocalDate incidenDate) {
        this.incidenDate = incidenDate;
    }

    public String getPrioritylevel() {
        return prioritylevel;
    }

    public void setPrioritylevel(String prioritylevel) {
        this.prioritylevel = prioritylevel;
    }

    public Deparment getDeparment() {
        return deparment;
    }

    public void setDeparment(Deparment deparment) {
        this.deparment = deparment;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<AssignStaff> getAssignStaff() {
        return assignStaff;
    }

    public void setAssignStaff(List<AssignStaff> assignStaff) {
        this.assignStaff = assignStaff;
    }
}