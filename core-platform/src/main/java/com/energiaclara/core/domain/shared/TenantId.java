package com.energiaclara.core.domain.shared;

import java.util.Objects;
import java.util.UUID;

public final class TenantId {
    private final UUID value;

    public TenantId(UUID value) {
        if (value == null) throw new InvalidValueObjectException("El tenantId es obligatorio");
        this.value = value;
    }

    public static TenantId newId() {
        return new TenantId(UUID.randomUUID());
    }

    public UUID getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TenantId tenantId)) return false;
        return value.equals(tenantId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
