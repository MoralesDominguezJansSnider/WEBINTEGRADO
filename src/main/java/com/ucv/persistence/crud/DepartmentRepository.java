package com.ucv.persistence.crud;

import com.ucv.persistence.entity.Deparment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Deparment,Long> {
    
}
