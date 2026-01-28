package com.project.DoAnThietKe.repository;

import com.project.DoAnThietKe.entity.Role;
import com.project.DoAnThietKe.entity.enumClass.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(RoleName name);
}