package com.portail.infrastructure.persistence.repository;

import com.portail.infrastructure.persistence.entity.ApplicationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaApplicationRepository extends JpaRepository<ApplicationEntity, Long> {
}
