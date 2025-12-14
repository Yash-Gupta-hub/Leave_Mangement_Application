package com.example.SpringbootJwtWings1T4.Repository;

import com.example.SpringbootJwtWings1T4.Model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepo extends JpaRepository<Role, Integer> {
}
