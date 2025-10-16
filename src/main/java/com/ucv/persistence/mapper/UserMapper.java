package com.ucv.persistence.mapper;
import org.mapstruct.*;
import com.ucv.persistence.entity.User;
import com.ucv.persistence.entity.Role;
import com.ucv.domain.dto.UserDTO;
@Mapper(componentModel = "spring")
public interface UserMapper {
    default UserDTO toDTO(User e){
        if(e==null) return null;
        UserDTO d = new UserDTO();
        d.setId(e.getId());
        d.setFirstname(e.getFirstname());
        d.setLastname(e.getLastname());
        d.setEmail(e.getEmail());
        d.setPhone(e.getPhone());
        d.setNickname(e.getNickname());
        d.setRole(e.getRole()!=null? e.getRole().name(): null);
        d.setCargo(e.getCargo());
        return d;
    }
    default User toEntity(UserDTO d){
        if(d==null) return null;
        User e = new User();
        e.setId(d.getId());
        e.setFirstname(d.getFirstname());
        e.setLastname(d.getLastname());
        e.setEmail(d.getEmail());
        e.setPhone(d.getPhone());
        e.setNickname(d.getNickname());
        if(d.getRole()!=null){ 
            try { e.setRole(Role.valueOf(d.getRole())); } catch(IllegalArgumentException ex) { /* ignore */ } 
        }
        e.setCargo(d.getCargo());
        return e;
    }
}
