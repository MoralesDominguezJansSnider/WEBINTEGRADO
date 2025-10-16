package com.ucv.domain.service;

import java.util.List;

import com.ucv.persistence.entity.User;

public interface StaffService {
    public List<User> getAll();

    public User getById(Long id);

    public List<User> findByRole();

    public void delete(Long id);

    public void update(User user);

}