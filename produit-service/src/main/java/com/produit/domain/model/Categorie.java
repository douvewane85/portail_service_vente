package com.produit.domain.model;

import lombok.Getter;

@Getter
public class Categorie {
    private final CategorieId categorieId;
    private final NomCategorie nom;

    public Categorie(CategorieId categorieId, NomCategorie nom) {
        this.categorieId = categorieId;
        this.nom = nom;
    }
}
