package com.energiaclara.core.domain.tenant;

import com.energiaclara.core.domain.shared.InvalidValueObjectException;

import java.util.Objects;

public final class TenantName {
    private final String value;

    public TenantName(String value) {
        if (value == null || value.isBlank()) throw new InvalidValueObjectException("El nombre del tenant es obligatorio");
        String normalized = value.trim();
        if (normalized.length() < 3) throw new InvalidValueObjectException("El nombre del tenant debe tener al menos 3 caracteres");
        if (normalized.length() > 120) throw new InvalidValueObjectException("El nombre del tenant no puede superar 120 caracteres");
        this.value = normalized;
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TenantName that)) return false;
        return value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
