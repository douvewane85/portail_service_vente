package com.vente.domain.model;

import java.math.BigDecimal;

public record Money(BigDecimal montant, String devise) {
    public Money {
        if (montant == null || montant.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le montant doit être positif ou nul");
        }
        if (devise == null || devise.isBlank()) {
            throw new IllegalArgumentException("La devise ne peut pas être vide");
        }
    }

    public Money add(Money other) {
        if (!this.devise.equals(other.devise)) {
            throw new IllegalArgumentException("Impossible d'additionner des montants de devises différentes");
        }
        return new Money(this.montant.add(other.montant), this.devise);
    }

    public Money multiply(int multiplicand) {
        if (multiplicand < 0) {
            throw new IllegalArgumentException("Le multiplicande ne peut pas être négatif");
        }
        return new Money(this.montant.multiply(BigDecimal.valueOf(multiplicand)), this.devise);
    }
}
