package com.produit.domain.repository;

import com.produit.domain.model.Categorie;
import com.produit.domain.model.CategorieId;
import java.util.List;
import java.util.Optional;

public interface CategorieRepository {
    Optional<Categorie> findById(CategorieId id);
    List<Categorie> findAll();
    Categorie save(Categorie categorie);
}
