package com.portail.domain.event;

import java.time.LocalDateTime;

public record UserRoleAssignedEvent(
        Long userId,
        Long roleId,
        LocalDateTime occurredOn
) {
    public UserRoleAssignedEvent {
        if (occurredOn == null) {
            occurredOn = LocalDateTime.now();
        }
    }
}
