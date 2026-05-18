package com.energiaclara.core.domain.ticket;

import com.energiaclara.core.domain.shared.InvalidValueObjectException;

import java.util.Objects;
import java.util.UUID;

public final class MaintenanceTicketId {
    private final UUID value;

    public MaintenanceTicketId(UUID value) {
        if (value == null) throw new InvalidValueObjectException("El maintenanceTicketId es obligatorio");
        this.value = value;
    }

    public static MaintenanceTicketId newId() {
        return new MaintenanceTicketId(UUID.randomUUID());
    }

    public UUID getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MaintenanceTicketId that)) return false;
        return value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
