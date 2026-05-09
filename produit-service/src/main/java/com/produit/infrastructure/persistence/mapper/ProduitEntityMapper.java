package com.produit.infrastructure.persistence.mapper;

import com.produit.domain.model.*;
import com.produit.infrastructure.persistence.entity.CategorieEntity;
import com.produit.infrastructure.persistence.entity.ProduitEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProduitEntityMapper {

    default Produit toDomain(ProduitEntity entity) {
        if (entity == null) return null;
        return new Produit(
                new ProduitId(entity.getId()),
                new NomProduit(entity.getNom()),
                entity.getDescription(),
                new Money(entity.getPrixMontant(), entity.getPrixDevise()),
                new Stock(entity.getStock()),
                new CategorieId(entity.getCategorieId())
        );
    }

    default ProduitEntity toEntity(Produit domain) {
        if (domain == null) return null;
        return ProduitEntity.builder()
                .id(domain.getProduitId() != null ? domain.getProduitId().value() : null)
                .nom(domain.getNom().value())
                .description(domain.getDescription())
                .prixMontant(domain.getPrix().montant())
                .prixDevise(domain.getPrix().devise())
                .stock(domain.getStock().value())
                .categorieId(domain.getCategorieId() != null ? domain.getCategorieId().value() : null)
                .build();
    }

    default Categorie toCategorieDomain(CategorieEntity entity) {
        if (entity == null) return null;
        return new Categorie(new CategorieId(entity.getId()), new NomCategorie(entity.getNom()));
    }

    default CategorieEntity toCategorieEntity(Categorie domain) {
        if (domain == null) return null;
        return CategorieEntity.builder()
                .id(domain.getCategorieId() != null ? domain.getCategorieId().value() : null)
                .nom(domain.getNom().value())
                .build();
    }
}
