package com.energiaclara.core.domain.challenge;

import com.energiaclara.core.domain.energy.KwhValue;
import com.energiaclara.core.domain.shared.InvalidValueObjectException;

public final class KwhTarget {
    private final KwhValue value;

    public KwhTarget(KwhValue value) {
        if (value == null) throw new InvalidValueObjectException("La meta kWh es obligatoria");
        if (value.getValue() <= 0) throw new InvalidValueObjectException("La meta kWh debe ser mayor a cero");
        this.value = value;
    }

    public KwhValue getValue() {
        return value;
    }
}
