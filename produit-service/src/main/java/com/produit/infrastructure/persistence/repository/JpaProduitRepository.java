package com.produit.infrastructure.persistence.repository;

import com.produit.infrastructure.persistence.entity.ProduitEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JpaProduitRepository extends JpaRepository<ProduitEntity, Long> {
    List<ProduitEntity> findByNomContainingIgnoreCase(String nom);
    List<ProduitEntity> findByCategorieId(Long categorieId);
}
