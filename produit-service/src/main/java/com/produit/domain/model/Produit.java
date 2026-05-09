package com.produit.domain.model;

import lombok.Getter;

@Getter
public class Produit {
    private final ProduitId produitId;
    private NomProduit nom;
    private String description;
    private Money prix;
    private Stock stock;
    private CategorieId categorieId;

    public Produit(ProduitId produitId, NomProduit nom, String description, Money prix, Stock stock, CategorieId categorieId) {
        this.produitId = produitId;
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.stock = stock;
        this.categorieId = categorieId;
    }

    public void updateDetails(NomProduit nom, String description, Money prix, CategorieId categorieId) {
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.categorieId = categorieId;
    }

    public void updateStock(Stock newStock) {
        this.stock = newStock;
    }
}
