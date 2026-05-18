package com.energiaclara.core.domain.energy;

import com.energiaclara.core.domain.shared.FacilityId;
import com.energiaclara.core.domain.shared.InvalidDomainStateException;

import java.time.Instant;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class EnergyBaseline {
    private final Map<FacilityId, KwhValue> expectedByFacility;
    private final KwhValue toleranceThreshold;

    public EnergyBaseline(Map<FacilityId, KwhValue> expectedByFacility, KwhValue toleranceThreshold) {
        if (expectedByFacility == null || expectedByFacility.isEmpty()) throw new InvalidDomainStateException("La linea base debe tener consumos esperados");
        if (toleranceThreshold == null) throw new InvalidDomainStateException("El umbral de tolerancia es obligatorio");
        this.expectedByFacility = Collections.unmodifiableMap(new HashMap<>(expectedByFacility));
        this.toleranceThreshold = toleranceThreshold;
    }

    public KwhValue getExpectedFor(FacilityId facilityId, Instant timestamp) {
        if (facilityId == null) throw new InvalidDomainStateException("La sede es obligatoria para consultar la linea base");
        KwhValue expected = expectedByFacility.get(facilityId);
        if (expected == null) throw new InvalidDomainStateException("No existe linea base para la sede indicada");
        return expected;
    }

    public KwhValue getToleranceThreshold() {
        return toleranceThreshold;
    }
}
