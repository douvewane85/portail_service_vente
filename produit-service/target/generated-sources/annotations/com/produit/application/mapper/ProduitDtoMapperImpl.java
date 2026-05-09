package com.produit.application.mapper;

import com.produit.application.dto.CategorieResponse;
import com.produit.application.dto.ProduitResponse;
import com.produit.domain.model.Categorie;
import com.produit.domain.model.CategorieId;
import com.produit.domain.model.Money;
import com.produit.domain.model.NomCategorie;
import com.produit.domain.model.NomProduit;
import com.produit.domain.model.Produit;
import com.produit.domain.model.ProduitId;
import com.produit.domain.model.Stock;
import java.math.BigDecimal;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-09T09:00:51+0000",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class ProduitDtoMapperImpl implements ProduitDtoMapper {

    @Override
    public ProduitResponse toResponse(Produit produit) {
        if ( produit == null ) {
            return null;
        }

        Long id = null;
        String nom = null;
        BigDecimal prix = null;
        String devise = null;
        int stock = 0;
        Long categorieId = null;
        String description = null;

        id = produitProduitIdValue( produit );
        nom = produitNomValue( produit );
        prix = produitPrixMontant( produit );
        devise = produitPrixDevise( produit );
        stock = produitStockValue( produit );
        categorieId = produitCategorieIdValue( produit );
        description = produit.getDescription();

        ProduitResponse produitResponse = new ProduitResponse( id, nom, description, prix, devise, stock, categorieId );

        return produitResponse;
    }

    @Override
    public CategorieResponse toCategorieResponse(Categorie categorie) {
        if ( categorie == null ) {
            return null;
        }

        Long id = null;
        String nom = null;

        id = categorieCategorieIdValue( categorie );
        nom = categorieNomValue( categorie );

        CategorieResponse categorieResponse = new CategorieResponse( id, nom );

        return categorieResponse;
    }

    private Long produitProduitIdValue(Produit produit) {
        if ( produit == null ) {
            return null;
        }
        ProduitId produitId = produit.getProduitId();
        if ( produitId == null ) {
            return null;
        }
        Long value = produitId.value();
        if ( value == null ) {
            return null;
        }
        return value;
    }

    private String produitNomValue(Produit produit) {
        if ( produit == null ) {
            return null;
        }
        NomProduit nom = produit.getNom();
        if ( nom == null ) {
            return null;
        }
        String value = nom.value();
        if ( value == null ) {
            return null;
        }
        return value;
    }

    private BigDecimal produitPrixMontant(Produit produit) {
        if ( produit == null ) {
            return null;
        }
        Money prix = produit.getPrix();
        if ( prix == null ) {
            return null;
        }
        BigDecimal montant = prix.montant();
        if ( montant == null ) {
            return null;
        }
        return montant;
    }

    private String produitPrixDevise(Produit produit) {
        if ( produit == null ) {
            return null;
        }
        Money prix = produit.getPrix();
        if ( prix == null ) {
            return null;
        }
        String devise = prix.devise();
        if ( devise == null ) {
            return null;
        }
        return devise;
    }

    private int produitStockValue(Produit produit) {
        if ( produit == null ) {
            return 0;
        }
        Stock stock = produit.getStock();
        if ( stock == null ) {
            return 0;
        }
        int value = stock.value();
        return value;
    }

    private Long produitCategorieIdValue(Produit produit) {
        if ( produit == null ) {
            return null;
        }
        CategorieId categorieId = produit.getCategorieId();
        if ( categorieId == null ) {
            return null;
        }
        Long value = categorieId.value();
        if ( value == null ) {
            return null;
        }
        return value;
    }

    private Long categorieCategorieIdValue(Categorie categorie) {
        if ( categorie == null ) {
            return null;
        }
        CategorieId categorieId = categorie.getCategorieId();
        if ( categorieId == null ) {
            return null;
        }
        Long value = categorieId.value();
        if ( value == null ) {
            return null;
        }
        return value;
    }

    private String categorieNomValue(Categorie categorie) {
        if ( categorie == null ) {
            return null;
        }
        NomCategorie nom = categorie.getNom();
        if ( nom == null ) {
            return null;
        }
        String value = nom.value();
        if ( value == null ) {
            return null;
        }
        return value;
    }
}
