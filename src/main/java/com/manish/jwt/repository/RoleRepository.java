package com.manish.jwt.repository;

import java.util.Optional;

import com.manish.jwt.entities.Role;
import com.manish.jwt.entities.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {
  Optional<Role> findByRoleName(Roles role);
}