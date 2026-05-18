package com.energiaclara.core.domain.energy;

import com.energiaclara.core.domain.shared.DomainException;

public final class AnomalyAlreadyAcknowledgedException extends DomainException {
    public AnomalyAlreadyAcknowledgedException(AnomalyId id) {
        super("La anomalia ya fue reconocida: " + id.getValue());
    }
}
