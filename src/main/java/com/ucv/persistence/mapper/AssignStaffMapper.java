package com.ucv.persistence.mapper;

import org.springframework.stereotype.Component;
import com.ucv.persistence.entity.AssignStaff;
import com.ucv.persistence.entity.Incident;
import com.ucv.persistence.entity.Report;
import com.ucv.persistence.entity.User;
import com.ucv.domain.dto.AssignStaffDTO;

@Component
public class AssignStaffMapper {
    public AssignStaffDTO toDTO(AssignStaff e){
        if(e==null) return null;
        AssignStaffDTO d = new AssignStaffDTO();
        d.setId(e.getId());
        d.setIncidentId(e.getIncident()!=null? e.getIncident().getId(): null);
        d.setRegisteredDate(e.getRegisteredDate());
        d.setAssignedUser(e.getAssignedUser());
        d.setUserId(e.getUser()!=null? e.getUser().getId(): null);
        d.setDateSolution(e.getDateSolution());
        d.setStatus(e.getStatus());
        d.setDescription(e.getDescription());
        d.setReportId(e.getReport()!=null? e.getReport().getId(): null);
        return d;
    }   
    public AssignStaff toEntity(AssignStaffDTO d){
        if(d==null) return null;
        AssignStaff e = new AssignStaff();
        e.setId(d.getId());
        if(d.getIncidentId()!=null){ Incident i=new Incident(); i.setId(d.getIncidentId()); e.setIncident(i); }
        e.setRegisteredDate(d.getRegisteredDate());
        e.setAssignedUser(d.getAssignedUser());
        if(d.getUserId()!=null){ User u=new User(); u.setId(d.getUserId()); e.setUser(u); }
        e.setDateSolution(d.getDateSolution());
        e.setStatus(d.getStatus());
        e.setDescription(d.getDescription());
        if(d.getReportId()!=null){ Report r=new Report(); r.setId(d.getReportId()); e.setReport(r); }
        return e;
    }
}
