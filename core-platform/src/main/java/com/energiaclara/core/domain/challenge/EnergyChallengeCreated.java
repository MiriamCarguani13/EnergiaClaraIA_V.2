package com.energiaclara.core.domain.challenge;

import com.energiaclara.core.domain.shared.DomainEvent;
import com.energiaclara.core.domain.shared.TenantId;

import java.time.Instant;

public record EnergyChallengeCreated(
        EnergyChallengeId challengeId,
        TenantId tenantId,
        KwhTarget target,
        Instant occurredAt
) implements DomainEvent {
    public EnergyChallengeCreated(EnergyChallengeId challengeId, TenantId tenantId, KwhTarget target) {
        this(challengeId, tenantId, target, Instant.now());
    }
}
