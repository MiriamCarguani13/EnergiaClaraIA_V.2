package com.energiaclara.core.domain.tenant;

import com.energiaclara.core.domain.shared.DomainEvent;
import com.energiaclara.core.domain.shared.InvalidDomainStateException;
import com.energiaclara.core.domain.shared.TenantId;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Tenant {
    private final TenantId id;
    private final TenantName name;
    private TenantStatus status;
    private final List<DomainEvent> domainEvents = new ArrayList<>();

    private Tenant(TenantId id, TenantName name, TenantStatus status) {
        if (id == null) throw new InvalidDomainStateException("El tenant debe tener identificador");
        if (name == null) throw new InvalidDomainStateException("El tenant debe tener nombre");
        if (status == null) throw new InvalidDomainStateException("El tenant debe tener estado");
        this.id = id;
        this.name = name;
        this.status = status;
    }

    public static Tenant register(TenantName name) {
        Tenant tenant = new Tenant(TenantId.newId(), name, TenantStatus.ACTIVE);
        tenant.domainEvents.add(new TenantCreated(tenant.id, tenant.name));
        return tenant;
    }

    public void suspend() {
        if (status == TenantStatus.ARCHIVED) throw new InvalidDomainStateException("No se puede suspender un tenant archivado");
        if (status == TenantStatus.SUSPENDED) throw new InvalidDomainStateException("El tenant ya esta suspendido");
        status = TenantStatus.SUSPENDED;
    }

    public void reactivate() {
        if (status == TenantStatus.ARCHIVED) throw new InvalidDomainStateException("No se puede reactivar un tenant archivado");
        if (status == TenantStatus.ACTIVE) throw new InvalidDomainStateException("El tenant ya esta activo");
        status = TenantStatus.ACTIVE;
    }

    public TenantId getId() {
        return id;
    }

    public TenantName getName() {
        return name;
    }

    public TenantStatus getStatus() {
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
