package com.vente.infrastructure.persistence.repository;

import com.vente.infrastructure.persistence.entity.VenteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaVenteRepository extends JpaRepository<VenteEntity, Long> {
    List<VenteEntity> findByClientNom(String clientNom);
}
