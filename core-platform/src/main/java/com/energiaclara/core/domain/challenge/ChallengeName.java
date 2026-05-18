package com.energiaclara.core.domain.challenge;

import com.energiaclara.core.domain.shared.InvalidValueObjectException;

public final class ChallengeName {
    private final String value;

    public ChallengeName(String value) {
        if (value == null || value.isBlank()) throw new InvalidValueObjectException("El nombre del reto es obligatorio");
        String normalized = value.trim();
        if (normalized.length() > 120) throw new InvalidValueObjectException("El nombre del reto no puede superar 120 caracteres");
        this.value = normalized;
    }

    public String getValue() {
        return value;
    }
}
