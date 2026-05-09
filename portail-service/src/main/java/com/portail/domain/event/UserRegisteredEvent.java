package com.portail.domain.event;

import java.time.LocalDateTime;

public record UserRegisteredEvent(
        Long userId,
        String username,
        String email,
        LocalDateTime occurredOn
) {
    public UserRegisteredEvent {
        if (occurredOn == null) {
            occurredOn = LocalDateTime.now();
        }
    }
}
