package com.produit.infrastructure.persistence.repository;

import com.produit.infrastructure.persistence.entity.CategorieEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaCategorieRepository extends JpaRepository<CategorieEntity, Long> {
}
