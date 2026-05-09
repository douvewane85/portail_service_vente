package com.vente.application.dto;

import java.math.BigDecimal;

public record LigneVenteDto(
        Long produitId,
        int quantite,
        BigDecimal prixUnitaire,
        String devise
) {}
