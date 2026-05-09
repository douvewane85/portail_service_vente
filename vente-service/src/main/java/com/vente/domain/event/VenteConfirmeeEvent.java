package com.vente.domain.event;

import java.time.LocalDateTime;

public record VenteConfirmeeEvent(
        Long venteId,
        LocalDateTime occurredOn
) {
    public VenteConfirmeeEvent {
        if (occurredOn == null) {
            occurredOn = LocalDateTime.now();
        }
    }
}
