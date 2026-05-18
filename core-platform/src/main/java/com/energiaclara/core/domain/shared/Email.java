package com.energiaclara.core.domain.shared;

import java.util.Objects;

public final class Email {
    private final String value;

    public Email(String value) {
        if (value == null || value.isBlank()) throw new InvalidValueObjectException("El email es obligatorio");
        String normalized = value.trim().toLowerCase();
        if (!normalized.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) throw new InvalidValueObjectException("Email invalido: " + value);
        this.value = normalized;
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Email email)) return false;
        return value.equals(email.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
