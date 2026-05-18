package com.energiaclara.core.domain.energy;

import com.energiaclara.core.domain.shared.DomainEvent;
import com.energiaclara.core.domain.shared.InvalidDomainStateException;
import com.energiaclara.core.domain.shared.TenantId;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class EnergyAnomaly {
    private final AnomalyId id;
    private final EnergyReadingId readingId;
    private final TenantId tenantId;
    private AnomalyStatus status;
    private final AnomalyType type;
    private final AnomalySeverity severity;
    private final KwhValue delta;
    private final List<DomainEvent> domainEvents = new ArrayList<>();

    private EnergyAnomaly(AnomalyId id, EnergyReadingId readingId, TenantId tenantId, AnomalyStatus status, AnomalyType type, AnomalySeverity severity, KwhValue delta) {
        if (id == null) throw new InvalidDomainStateException("La anomalia debe tener identificador");
        if (readingId == null) throw new InvalidDomainStateException("La anomalia debe originarse en una lectura");
        if (tenantId == null) throw new InvalidDomainStateException("La anomalia debe pertenecer a un tenant");
        if (status == null) throw new InvalidDomainStateException("La anomalia debe tener estado");
        if (type == null) throw new InvalidDomainStateException("La anomalia debe tener tipo");
        if (severity == null) throw new InvalidDomainStateException("La anomalia debe tener severidad");
        if (delta == null) throw new InvalidDomainStateException("La anomalia debe tener delta kWh");
        this.id = id;
        this.readingId = readingId;
        this.tenantId = tenantId;
        this.status = status;
        this.type = type;
        this.severity = severity;
        this.delta = delta;
    }

    public static EnergyAnomaly detect(EnergyReadingId readingId, TenantId tenantId, AnomalyType type, AnomalySeverity severity, KwhValue delta) {
        EnergyAnomaly anomaly = new EnergyAnomaly(AnomalyId.newId(), readingId, tenantId, AnomalyStatus.NEW, type, severity, delta);
        anomaly.domainEvents.add(new AnomalyDetected(anomaly.id, tenantId, type, severity));
        return anomaly;
    }

    public void acknowledge() {
        if (status != AnomalyStatus.NEW) throw new AnomalyAlreadyAcknowledgedException(id);
        status = AnomalyStatus.ACKNOWLEDGED;
    }

    public void resolve() {
        if (status == AnomalyStatus.RESOLVED) throw new InvalidDomainStateException("La anomalia ya esta resuelta");
        if (status == AnomalyStatus.DISMISSED) throw new InvalidDomainStateException("No se puede resolver una anomalia descartada");
        status = AnomalyStatus.RESOLVED;
    }

    public AnomalyId getId() {
        return id;
    }

    public EnergyReadingId getReadingId() {
        return readingId;
    }

    public TenantId getTenantId() {
        return tenantId;
    }

    public AnomalyStatus getStatus() {
        return status;
    }

    public AnomalyType getType() {
        return type;
    }

    public AnomalySeverity getSeverity() {
        return severity;
    }

    public KwhValue getDelta() {
        return delta;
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
