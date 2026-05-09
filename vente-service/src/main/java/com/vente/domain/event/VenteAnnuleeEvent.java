package com.vente.domain.event;

import java.time.LocalDateTime;

public record VenteAnnuleeEvent(
        Long venteId,
        LocalDateTime occurredOn
) {
    public VenteAnnuleeEvent {
        if (occurredOn == null) {
            occurredOn = LocalDateTime.now();
        }
    }
}
