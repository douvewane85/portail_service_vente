package com.produit.domain.event;

import java.time.LocalDateTime;

public record StockMisAJourEvent(
        Long produitId,
        int ancienStock,
        int nouveauStock,
        LocalDateTime occurredOn
) {
    public StockMisAJourEvent {
        if (occurredOn == null) occurredOn = LocalDateTime.now();
    }
}
