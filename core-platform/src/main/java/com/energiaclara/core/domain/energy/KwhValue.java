package com.energiaclara.core.domain.energy;

import java.util.Objects;

public final class KwhValue {
    private final double value;

    public KwhValue(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) throw new InvalidKwhValueException("El consumo debe ser un numero valido: " + value);
        if (value < 0) throw new InvalidKwhValueException("El consumo no puede ser negativo: " + value);
        if (value > 999_999) throw new InvalidKwhValueException("Valor fuera de rango fisico: " + value);
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    public boolean isGreaterThan(KwhValue other) {
        if (other == null) throw new InvalidKwhValueException("El valor a comparar es obligatorio");
        return value > other.value;
    }

    public KwhValue subtract(KwhValue other) {
        if (other == null) throw new InvalidKwhValueException("El valor a restar es obligatorio");
        return new KwhValue(Math.max(0, value - other.value));
    }

    public KwhValue add(KwhValue other) {
        if (other == null) throw new InvalidKwhValueException("El valor a sumar es obligatorio");
        return new KwhValue(value + other.value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof KwhValue kwhValue)) return false;
        return Double.compare(value, kwhValue.value) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
