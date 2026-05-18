package com.energiaclara.core.domain.energy;

import com.energiaclara.core.domain.shared.DomainEvent;
import com.energiaclara.core.domain.shared.FacilityId;
import com.energiaclara.core.domain.shared.InvalidDomainStateException;
import com.energiaclara.core.domain.shared.TenantId;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class EnergyReading {
    private final EnergyReadingId id;
    private final TenantId tenantId;
    private final FacilityId facilityId;
    private final KwhValue kwhValue;
    private final Instant timestamp;
    private final List<DomainEvent> domainEvents = new ArrayList<>();

    private EnergyReading(EnergyReadingId id, TenantId tenantId, FacilityId facilityId, KwhValue kwhValue, Instant timestamp) {
        if (id == null) throw new InvalidDomainStateException("La lectura debe tener identificador");
        if (tenantId == null) throw new InvalidDomainStateException("La lectura debe pertenecer a un tenant");
        if (facilityId == null) throw new InvalidDomainStateException("La lectura debe pertenecer a una sede");
        if (kwhValue == null) throw new InvalidDomainStateException("La lectura debe tener valor kWh");
        if (timestamp == null) throw new InvalidDomainStateException("La lectura debe tener fecha de medicion");
        this.id = id;
        this.tenantId = tenantId;
        this.facilityId = facilityId;
        this.kwhValue = kwhValue;
        this.timestamp = timestamp;
    }

    public static EnergyReading register(TenantId tenantId, FacilityId facilityId, KwhValue kwhValue, Instant timestamp) {
        EnergyReading reading = new EnergyReading(EnergyReadingId.newId(), tenantId, facilityId, kwhValue, timestamp);
        reading.domainEvents.add(new EnergyReadingRegistered(reading.id, tenantId, facilityId, kwhValue, timestamp));
        return reading;
    }

    public EnergyReadingId getId() {
        return id;
    }

    public TenantId getTenantId() {
        return tenantId;
    }

    public FacilityId getFacilityId() {
        return facilityId;
    }

    public KwhValue getKwhValue() {
        return kwhValue;
    }

    public Instant getTimestamp() {
        return timestamp;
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
