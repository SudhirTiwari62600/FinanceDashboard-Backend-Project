package com.finance.finance_dashboard.UserManagement.repository;

import com.finance.finance_dashboard.UserManagement.entity.Role;
import com.finance.finance_dashboard.UserManagement.entity.RoleType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(RoleType name);

}