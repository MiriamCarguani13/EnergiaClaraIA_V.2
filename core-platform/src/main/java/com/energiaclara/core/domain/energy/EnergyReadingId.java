package com.energiaclara.core.domain.energy;

import com.energiaclara.core.domain.shared.InvalidValueObjectException;

import java.util.Objects;
import java.util.UUID;

public final class EnergyReadingId {
    private final UUID value;

    public EnergyReadingId(UUID value) {
        if (value == null) throw new InvalidValueObjectException("El energyReadingId es obligatorio");
        this.value = value;
    }

    public static EnergyReadingId newId() {
        return new EnergyReadingId(UUID.randomUUID());
    }

    public UUID getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EnergyReadingId that)) return false;
        return value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
