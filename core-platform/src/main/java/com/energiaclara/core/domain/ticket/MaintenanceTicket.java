package com.energiaclara.core.domain.ticket;

import com.energiaclara.core.domain.energy.AnomalyId;
import com.energiaclara.core.domain.shared.DomainEvent;
import com.energiaclara.core.domain.shared.InvalidDomainStateException;
import com.energiaclara.core.domain.shared.TenantId;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class MaintenanceTicket {
    private final MaintenanceTicketId id;
    private final TenantId tenantId;
    private final AnomalyId anomalyId;
    private final TicketTitle title;
    private final TicketPriority priority;
    private TicketStatus status;
    private final List<DomainEvent> domainEvents = new ArrayList<>();

    private MaintenanceTicket(MaintenanceTicketId id, TenantId tenantId, AnomalyId anomalyId, TicketTitle title, TicketPriority priority, TicketStatus status) {
        if (id == null) throw new InvalidDomainStateException("El ticket debe tener identificador");
        if (tenantId == null) throw new InvalidDomainStateException("El ticket debe pertenecer a un tenant");
        if (anomalyId == null) throw new InvalidDomainStateException("El ticket debe estar asociado a una anomalia");
        if (title == null) throw new InvalidDomainStateException("El ticket debe tener titulo");
        if (priority == null) throw new InvalidDomainStateException("El ticket debe tener prioridad");
        if (status == null) throw new InvalidDomainStateException("El ticket debe tener estado");
        this.id = id;
        this.tenantId = tenantId;
        this.anomalyId = anomalyId;
        this.title = title;
        this.priority = priority;
        this.status = status;
    }

    public static MaintenanceTicket openFromAnomaly(TenantId tenantId, AnomalyId anomalyId, TicketTitle title, TicketPriority priority) {
        MaintenanceTicket ticket = new MaintenanceTicket(MaintenanceTicketId.newId(), tenantId, anomalyId, title, priority, TicketStatus.OPEN);
        ticket.domainEvents.add(new MaintenanceTicketOpened(ticket.id, tenantId, anomalyId, priority));
        return ticket;
    }

    public void startProgress() {
        if (status != TicketStatus.OPEN) throw new InvalidDomainStateException("Solo un ticket abierto puede pasar a en progreso");
        status = TicketStatus.IN_PROGRESS;
    }

    public void resolve() {
        if (status == TicketStatus.CANCELLED) throw new InvalidDomainStateException("No se puede resolver un ticket cancelado");
        if (status == TicketStatus.RESOLVED) throw new InvalidDomainStateException("El ticket ya esta resuelto");
        status = TicketStatus.RESOLVED;
    }

    public MaintenanceTicketId getId() {
        return id;
    }

    public TenantId getTenantId() {
        return tenantId;
    }

    public AnomalyId getAnomalyId() {
        return anomalyId;
    }

    public TicketTitle getTitle() {
        return title;
    }

    public TicketPriority getPriority() {
        return priority;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public List<DomainEvent> pullDomainEvents() {
        List<DomainEvent> events = List.copyOf(domainEvents);
        domainEvents.clear();
        return events;
    }

    public List<DomainEvent> peekDomainEvents() {
        return Collections.unmodifiableList(domainEvents);
    }
}
