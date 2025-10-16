package com.ucv.persistence.mapper;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.ucv.persistence.entity.Category;
import com.ucv.domain.dto.CategoryDTO;

@Component
public class CategoryMapper {
    public CategoryDTO toDTO(Category e){
        if(e==null) return null;
        CategoryDTO d = new CategoryDTO();
        d.setId(e.getId());
        d.setType(e.getType());
        d.setPrioritylevel(e.getPrioritylevel());
        d.setCategory(e.getCategory());
        d.setDescription(e.getDescription());
        // Map registeredDate (LocalDateTime) -> resolutionDate (LocalDate) if present
        if(e.getRegisteredDate()!=null){
            d.setResolutionDate(e.getRegisteredDate().toLocalDate());
        }
        // Keep a Spanish "descripcion" field in DTO populated from entity description
        d.setDescripcion(e.getDescription());
        return d;
    }
    public Category toEntity(CategoryDTO d){
        if(d==null) return null;
        Category e = new Category();
        e.setId(d.getId());
        e.setType(d.getType());
        e.setPrioritylevel(d.getPrioritylevel());
        e.setCategory(d.getCategory());
        // Prefer explicit description field from DTO; fall back to descripcion if needed
        if(d.getDescription() != null){
            e.setDescription(d.getDescription());
        } else if(d.getDescripcion() != null){
            e.setDescription(d.getDescripcion());
        }
        // Map resolutionDate (LocalDate) -> registeredDate (LocalDateTime) if present
        if(d.getResolutionDate()!=null){
            e.setRegisteredDate(LocalDateTime.of(d.getResolutionDate().getYear(),
                    d.getResolutionDate().getMonthValue(), d.getResolutionDate().getDayOfMonth(), 0, 0));
        }
        return e;
    }
}
