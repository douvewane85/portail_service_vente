package com.produit.domain.repository;

import com.produit.domain.model.CategorieId;
import com.produit.domain.model.Produit;
import com.produit.domain.model.ProduitId;
import java.util.List;
import java.util.Optional;

public interface ProduitRepository {
    Optional<Produit> findById(ProduitId id);
    List<Produit> findAll();
    List<Produit> findByNom(String nom);
    List<Produit> findByCategorieId(CategorieId id);
    Produit save(Produit produit);
    void delete(ProduitId id);
}
