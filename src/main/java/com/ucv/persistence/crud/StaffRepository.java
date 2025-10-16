package com.ucv.persistence.crud;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ucv.persistence.entity.Role;
import com.ucv.persistence.entity.User;
import java.util.List;

@Repository
public interface StaffRepository extends JpaRepository<User, Long> {
    List<User> findByActiveTrue();
    List<User> findByRole(Role role);
}
