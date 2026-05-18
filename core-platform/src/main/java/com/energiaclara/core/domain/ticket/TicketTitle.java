package com.energiaclara.core.domain.ticket;

import com.energiaclara.core.domain.shared.InvalidValueObjectException;

public final class TicketTitle {
    private final String value;

    public TicketTitle(String value) {
        if (value == null || value.isBlank()) throw new InvalidValueObjectException("El titulo del ticket es obligatorio");
        String normalized = value.trim();
        if (normalized.length() > 160) throw new InvalidValueObjectException("El titulo del ticket no puede superar 160 caracteres");
        this.value = normalized;
    }

    public String getValue() {
        return value;
    }
}
