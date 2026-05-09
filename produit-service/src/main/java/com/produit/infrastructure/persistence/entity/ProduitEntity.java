package com.produit.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "produits")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProduitEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nom;

    private String description;

    @Column(nullable = false)
    private BigDecimal prixMontant;

    @Column(nullable = false)
    private String prixDevise;

    @Column(nullable = false)
    private int stock;

    @Column(name = "categorie_id")
    private Long categorieId;
}
