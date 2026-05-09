package com.vente.domain.model;

public class LigneVente {
    private final LigneVenteId ligneVenteId;
    private final ProduitId produitId;
    private final Quantite quantite;
    private final Money prixUnitaire;

    public LigneVente(LigneVenteId ligneVenteId, ProduitId produitId, Quantite quantite, Money prixUnitaire) {
        if (produitId == null || quantite == null || prixUnitaire == null) {
            throw new IllegalArgumentException("Les informations de la ligne de vente sont obligatoires");
        }
        this.ligneVenteId = ligneVenteId;
        this.produitId = produitId;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
    }

    public LigneVenteId getLigneVenteId() {
        return ligneVenteId;
    }

    public ProduitId getProduitId() {
        return produitId;
    }

    public Quantite getQuantite() {
        return quantite;
    }

    public Money getPrixUnitaire() {
        return prixUnitaire;
    }

    public Money sousTotal() {
        return prixUnitaire.multiply(quantite.value());
    }
}
