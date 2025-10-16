package com.ucv.persistence.mapper;

import com.ucv.persistence.entity.Incident;
import com.ucv.persistence.entity.Category;
import com.ucv.persistence.entity.Deparment;
import com.ucv.persistence.entity.User;
import com.ucv.domain.dto.IncidentDTO;
import org.springframework.stereotype.Component;

@Component
public class IncidentMapper {
    public IncidentDTO toDTO(Incident e){
        if(e==null) return null;
        IncidentDTO d = new IncidentDTO();
        d.setId(e.getId());
        // Entity uses 'description', 'prioritylevel', and 'incidenDate' field names
        d.setProblem(e.getDescription());
        d.setPriority(e.getPrioritylevel());
        d.setStatus(null); // status not present on entity
        d.setRegisteredDate(e.getRegisteredDate());
        d.setSolutionDate(e.getIncidenDate());
        d.setDeparmentId(e.getDeparment()!=null? e.getDeparment().getId(): null);
        d.setCategoryId(e.getCategory()!=null? e.getCategory().getId(): null);
        d.setUserId(e.getUser()!=null? e.getUser().getId(): null);
        return d;
    }
    public Incident toEntity(IncidentDTO d){
        if(d==null) return null;
        Incident e = new Incident();
        e.setId(d.getId());
        e.setDescription(d.getProblem());
        e.setPrioritylevel(d.getPriority());
        // status not available on entity - ignored
        e.setRegisteredDate(d.getRegisteredDate());
        e.setIncidenDate(d.getSolutionDate());
        if(d.getDeparmentId()!=null){ Deparment dep=new Deparment(); dep.setId(d.getDeparmentId()); e.setDeparment(dep); }
        if(d.getCategoryId()!=null){ Category c=new Category(); c.setId(d.getCategoryId()); e.setCategory(c); }
        if(d.getUserId()!=null){ User u=new User(); u.setId(d.getUserId()); e.setUser(u); }
        return e;
    }
    // Utility to map list of entities to list of DTOs
    public java.util.List<IncidentDTO> toDTO(java.util.List<Incident> list){
        if(list==null) return null;
        java.util.List<IncidentDTO> out = new java.util.ArrayList<>();
        for(Incident i: list) out.add(toDTO(i));
        return out;
    }
}
