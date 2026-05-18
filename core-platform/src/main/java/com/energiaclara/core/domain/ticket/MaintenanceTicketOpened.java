package com.energiaclara.core.domain.ticket;

import com.energiaclara.core.domain.energy.AnomalyId;
import com.energiaclara.core.domain.shared.DomainEvent;
import com.energiaclara.core.domain.shared.TenantId;

import java.time.Instant;

public record MaintenanceTicketOpened(
        MaintenanceTicketId ticketId,
        TenantId tenantId,
        AnomalyId anomalyId,
        TicketPriority priority,
        Instant occurredAt
) implements DomainEvent {
    public MaintenanceTicketOpened(MaintenanceTicketId ticketId, TenantId tenantId, AnomalyId anomalyId, TicketPriority priority) {
        this(ticketId, tenantId, anomalyId, priority, Instant.now());
    }
}
