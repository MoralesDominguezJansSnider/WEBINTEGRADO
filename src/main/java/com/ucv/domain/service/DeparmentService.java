package com.ucv.domain.service;

import java.util.List;

import com.ucv.persistence.entity.Deparment;

public interface DeparmentService {
    public List<Deparment> getAll();
    public Deparment getById(Long id);
    public void save(Deparment deparment);
    public void update(Deparment deparment);
    public void delete(Long id);
}
