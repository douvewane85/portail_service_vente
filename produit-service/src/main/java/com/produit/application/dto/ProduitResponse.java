package com.produit.application.dto;

import java.math.BigDecimal;

public record ProduitResponse(
        Long id,
        String nom,
        String description,
        BigDecimal prix,
        String devise,
        int stock,
        Long categorieId
) {}
