package com.energiaclara.core.domain.shared;

import java.time.Instant;

public final class AuditInfo {
    private final UserId createdBy;
    private final Instant createdAt;

    public AuditInfo(UserId createdBy, Instant createdAt) {
        if (createdBy == null) throw new InvalidValueObjectException("El usuario creador es obligatorio");
        if (createdAt == null) throw new InvalidValueObjectException("La fecha de creacion es obligatoria");
        this.createdBy = createdBy;
        this.createdAt = createdAt;
    }

    public UserId getCreatedBy() {
        return createdBy;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
