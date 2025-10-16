package com.ucv.persistence.mapper;

import org.springframework.stereotype.Component;
import com.ucv.persistence.entity.Deparment;
import com.ucv.domain.dto.DeparmentDTO;

@Component
public class DeparmentMapper {
    public DeparmentDTO toDTO(Deparment e){
        if(e==null) return null;
        DeparmentDTO d = new DeparmentDTO();
        d.setId(e.getId());
        d.setName(e.getName());
        // Deparment entity doesn't have description/status fields; map available properties instead
        d.setDescription(e.getRegisteredUser());
        d.setStatus(e.getCode());
        return d;
    }
    public Deparment toEntity(DeparmentDTO d){
        if(d==null) return null;
        Deparment e = new Deparment();
        e.setId(d.getId());
        e.setName(d.getName());
        // store DTO description into registeredUser to preserve the value, and status into code
        e.setRegisteredUser(d.getDescription());
        e.setCode(d.getStatus());
        return e;
    }
}
