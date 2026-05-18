package com.energiaclara.core.domain.energy;

import com.energiaclara.core.domain.shared.InvalidValueObjectException;

import java.util.Objects;
import java.util.UUID;

public final class AnomalyId {
    private final UUID value;

    public AnomalyId(UUID value) {
        if (value == null) throw new InvalidValueObjectException("El anomalyId es obligatorio");
        this.value = value;
    }

    public static AnomalyId newId() {
        return new AnomalyId(UUID.randomUUID());
    }

    public UUID getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AnomalyId anomalyId)) return false;
        return value.equals(anomalyId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
