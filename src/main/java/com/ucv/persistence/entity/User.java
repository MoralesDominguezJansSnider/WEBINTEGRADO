package com.ucv.persistence.entity;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Users")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstname;
    private String lastname;
    private String email;
    private String phone;
    private String nickname;
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String cargo;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Incident> incident;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<AssignStaff> assignStaff;

    private Boolean active = true;

    // Constructores
    public User() {
    }

    public User(Long id, String firstname, String lastname, String email, String phone, String nickname,
                String password, Role role, String cargo, List<Incident> incident,
                List<AssignStaff> assignStaff, Boolean active) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.phone = phone;
        this.nickname = nickname;
        this.password = password;
        this.role = role;
        this.cargo = cargo;
        this.incident = incident;
        this.assignStaff = assignStaff;
        this.active = active;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }

    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }

    @Override
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public List<Incident> getIncident() { return incident; }
    public void setIncident(List<Incident> incident) { this.incident = incident; }

    public List<AssignStaff> getAssignStaff() { return assignStaff; }
    public void setAssignStaff(List<AssignStaff> assignStaff) { this.assignStaff = assignStaff; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }

    // UserDetails
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (role == null) return List.of();
        return List.of(new SimpleGrantedAuthority(role.name()));
    }

    @Override
    public String getUsername() { return this.email; }

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() { return Boolean.TRUE.equals(this.active); }
}