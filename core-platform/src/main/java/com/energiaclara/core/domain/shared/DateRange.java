package com.energiaclara.core.domain.shared;

import java.time.Instant;

public final class DateRange {
    private final Instant startsAt;
    private final Instant endsAt;

    public DateRange(Instant startsAt, Instant endsAt) {
        if (startsAt == null) throw new InvalidValueObjectException("La fecha inicial es obligatoria");
        if (endsAt == null) throw new InvalidValueObjectException("La fecha final es obligatoria");
        if (!endsAt.isAfter(startsAt)) throw new InvalidValueObjectException("La fecha final debe ser posterior a la inicial");
        this.startsAt = startsAt;
        this.endsAt = endsAt;
    }

    public Instant getStartsAt() {
        return startsAt;
    }

    public Instant getEndsAt() {
        return endsAt;
    }

    public boolean contains(Instant instant) {
        if (instant == null) return false;
        return !instant.isBefore(startsAt) && instant.isBefore(endsAt);
    }
}
