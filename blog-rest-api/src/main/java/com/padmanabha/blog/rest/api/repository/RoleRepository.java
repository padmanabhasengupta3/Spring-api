package com.padmanabha.blog.rest.api.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.padmanabha.blog.rest.api.entity.Role;import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);

}
