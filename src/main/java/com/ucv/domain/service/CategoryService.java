package com.ucv.domain.service;

import com.ucv.persistence.entity.Category;

import java.util.List;

public interface CategoryService {
    public List<Category> getAll();
    public Category getById(Long id);
    public void save(Category category);
    public void update(Category category);
    public void delete(Long id);
}
