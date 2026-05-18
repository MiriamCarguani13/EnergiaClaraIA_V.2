package com.energiaclara.core.domain.challenge;

import com.energiaclara.core.domain.shared.InvalidValueObjectException;

import java.util.Objects;
import java.util.UUID;

public final class EnergyChallengeId {
    private final UUID value;

    public EnergyChallengeId(UUID value) {
        if (value == null) throw new InvalidValueObjectException("El energyChallengeId es obligatorio");
        this.value = value;
    }

    public static EnergyChallengeId newId() {
        return new EnergyChallengeId(UUID.randomUUID());
    }

    public UUID getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EnergyChallengeId that)) return false;
        return value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
