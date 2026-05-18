package com.energiaclara.core.domain.shared;

import java.util.Objects;
import java.util.UUID;

public final class FacilityId {
    private final UUID value;

    public FacilityId(UUID value) {
        if (value == null) throw new InvalidValueObjectException("El facilityId es obligatorio");
        this.value = value;
    }

    public UUID getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FacilityId that)) return false;
        return value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
