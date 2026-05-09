package com.vente.domain.event;

import com.vente.domain.model.Money;
import java.time.LocalDateTime;

public record VenteCreeeEvent(
        Long venteId,
        String clientNom,
        Money montantTotal,
        LocalDateTime occurredOn
) {
    public VenteCreeeEvent {
        if (occurredOn == null) {
            occurredOn = LocalDateTime.now();
        }
    }
}
