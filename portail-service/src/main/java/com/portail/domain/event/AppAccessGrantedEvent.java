package com.portail.domain.event;

import java.time.LocalDateTime;
import java.util.List;

public record AppAccessGrantedEvent(
        Long userId,
        Long applicationId,
        List<String> permissions,
        LocalDateTime occurredOn
) {
    public AppAccessGrantedEvent {
        if (permissions == null) {
            permissions = List.of();
        } else {
            permissions = List.copyOf(permissions);
        }
        if (occurredOn == null) {
            occurredOn = LocalDateTime.now();
        }
    }
}
