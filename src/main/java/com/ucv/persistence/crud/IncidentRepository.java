package com.ucv.persistence.crud;

import com.ucv.persistence.entity.Incident;
import com.ucv.persistence.entity.User;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IncidentRepository extends JpaRepository<Incident,Long> {
    List<Incident> findByUser(User user);
}
