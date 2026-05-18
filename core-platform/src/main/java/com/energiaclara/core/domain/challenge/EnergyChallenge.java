package com.energiaclara.core.domain.challenge;

import com.energiaclara.core.domain.energy.KwhValue;
import com.energiaclara.core.domain.shared.DateRange;
import com.energiaclara.core.domain.shared.DomainEvent;
import com.energiaclara.core.domain.shared.InvalidDomainStateException;
import com.energiaclara.core.domain.shared.TenantId;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class EnergyChallenge {
    private final EnergyChallengeId id;
    private final TenantId tenantId;
    private final ChallengeName name;
    private final KwhTarget target;
    private final DateRange activePeriod;
    private ChallengeStatus status;
    private final List<DomainEvent> domainEvents = new ArrayList<>();

    private EnergyChallenge(EnergyChallengeId id, TenantId tenantId, ChallengeName name, KwhTarget target, DateRange activePeriod, ChallengeStatus status) {
        if (id == null) throw new InvalidDomainStateException("El reto debe tener identificador");
        if (tenantId == null) throw new InvalidDomainStateException("El reto debe pertenecer a un tenant");
        if (name == null) throw new InvalidDomainStateException("El reto debe tener nombre");
        if (target == null) throw new InvalidDomainStateException("El reto debe tener meta");
        if (activePeriod == null) throw new InvalidDomainStateException("El reto debe tener periodo activo");
        if (status == null) throw new InvalidDomainStateException("El reto debe tener estado");
        this.id = id;
        this.tenantId = tenantId;
        this.name = name;
        this.target = target;
        this.activePeriod = activePeriod;
        this.status = status;
    }

    public static EnergyChallenge launch(TenantId tenantId, ChallengeName name, KwhTarget target, DateRange activePeriod) {
        EnergyChallenge challenge = new EnergyChallenge(EnergyChallengeId.newId(), tenantId, name, target, activePeriod, ChallengeStatus.ACTIVE);
        challenge.domainEvents.add(new EnergyChallengeCreated(challenge.id, tenantId, target));
        return challenge;
    }

    public void evaluate(KwhValue savedKwh) {
        if (status != ChallengeStatus.ACTIVE) throw new InvalidDomainStateException("Solo un reto activo puede evaluarse");
        if (ChallengePolicy.isCompleted(target, savedKwh)) {
            status = ChallengeStatus.COMPLETED;
        }
    }

    public void cancel() {
        if (status != ChallengeStatus.ACTIVE) throw new InvalidDomainStateException("Solo un reto activo puede cancelarse");
        status = ChallengeStatus.CANCELLED;
    }

    public EnergyChallengeId getId() {
        return id;
    }

    public TenantId getTenantId() {
        return tenantId;
    }

    public ChallengeName getName() {
        return name;
    }

    public KwhTarget getTarget() {
        return target;
    }

    public DateRange getActivePeriod() {
        return activePeriod;
    }

    public ChallengeStatus getStatus() {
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
