package com.ucv.persistence.crud;

import com.ucv.persistence.entity.AssignStaff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssignStaffRepository extends JpaRepository<AssignStaff,Long> {

    
}