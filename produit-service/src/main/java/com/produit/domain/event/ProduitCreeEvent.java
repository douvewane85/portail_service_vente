package com.produit.domain.event;

import com.produit.domain.model.Money;
import java.time.LocalDateTime;

public record ProduitCreeEvent(
        Long produitId,
        String nomProduit,
        Money prix,
        LocalDateTime occurredOn
) {
    public ProduitCreeEvent {
        if (occurredOn == null) occurredOn = LocalDateTime.now();
    }
}
