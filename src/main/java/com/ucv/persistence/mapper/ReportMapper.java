package com.ucv.persistence.mapper;
import org.mapstruct.*;
import com.ucv.persistence.entity.Report;
import com.ucv.persistence.entity.Incident;
import com.ucv.persistence.entity.User;
import com.ucv.domain.dto.ReportDTO;
@Mapper(componentModel = "spring")
public interface ReportMapper {
    default ReportDTO toDTO(Report e){
        if(e==null) return null;
        ReportDTO d = new ReportDTO();
        d.setId(e.getId());
        // Report entity has 'actions','status','resolutionDate','descripcion'
        d.setTitle(e.getActions());
        d.setDescription(e.getStatus());
        d.setCreatedAt(e.getResolutionDate()!=null? e.getResolutionDate().atStartOfDay(): null);
        d.setIncidentId(e.getAssignStaff()!=null && e.getAssignStaff().getIncident()!=null? e.getAssignStaff().getIncident().getId(): null);
        d.setUserId(e.getUser()!=null? e.getUser().getId(): null);
        return d;
    }
    default Report toEntity(ReportDTO d){
        if(d==null) return null;
        Report e = new Report();
        e.setId(d.getId());
        e.setActions(d.getTitle());
        e.setStatus(d.getDescription());
        e.setResolutionDate(d.getCreatedAt()!=null? d.getCreatedAt().toLocalDate(): null);
        if(d.getIncidentId()!=null){ Incident i=new Incident(); i.setId(d.getIncidentId()); /* need AssignStaff relation; skipping assignStaff */ }
        if(d.getUserId()!=null){ User u=new User(); u.setId(d.getUserId()); e.setUser(u); }
        return e;
    }
}
