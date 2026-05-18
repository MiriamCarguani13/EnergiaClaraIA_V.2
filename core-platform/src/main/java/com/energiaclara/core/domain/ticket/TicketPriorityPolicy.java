package com.energiaclara.core.domain.ticket;

import com.energiaclara.core.domain.energy.AnomalySeverity;
import com.energiaclara.core.domain.energy.KwhValue;
import com.energiaclara.core.domain.shared.InvalidDomainStateException;

public final class TicketPriorityPolicy {
    private TicketPriorityPolicy() {
    }

    public static TicketPriority calculatePriority(AnomalySeverity severity, KwhValue avoidableLoss) {
        if (severity == null) throw new InvalidDomainStateException("La severidad es obligatoria para calcular prioridad");
        if (avoidableLoss == null) throw new InvalidDomainStateException("La perdida evitable es obligatoria para calcular prioridad");
        if (severity == AnomalySeverity.CRITICAL) return TicketPriority.URGENT;
        if (severity == AnomalySeverity.WARNING && avoidableLoss.getValue() > 100) return TicketPriority.HIGH;
        if (severity == AnomalySeverity.WARNING) return TicketPriority.MEDIUM;
        return TicketPriority.LOW;
    }
}
