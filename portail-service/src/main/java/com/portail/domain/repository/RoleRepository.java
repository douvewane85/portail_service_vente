package com.portail.domain.repository;

import com.portail.domain.model.Role;
import com.portail.domain.model.RoleId;

import java.util.Optional;

public interface RoleRepository {
    Optional<Role> findById(RoleId id);
    Optional<Role> findByName(String name);
    Role save(Role role);
}
