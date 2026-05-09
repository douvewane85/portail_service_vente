package com.produit.domain.model;

import java.math.BigDecimal;

public record Money(BigDecimal montant, String devise) {
    public Money {
        if (montant == null || montant.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le montant doit être positif ou nul");
        }
        if (devise == null || devise.isBlank()) {
            throw new IllegalArgumentException("La devise est obligatoire");
        }
    }
}
