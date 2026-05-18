package com.energiaclara.core.domain.energy;

import com.energiaclara.core.domain.shared.InvalidDomainStateException;

public final class AnomalyPolicy {
    private AnomalyPolicy() {
    }

    public static boolean isAnomaly(EnergyReading reading, EnergyBaseline baseline) {
        if (reading == null) throw new InvalidDomainStateException("La lectura es obligatoria para detectar anomalias");
        if (baseline == null) throw new InvalidDomainStateException("La linea base es obligatoria para detectar anomalias");
        KwhValue expected = baseline.getExpectedFor(reading.getFacilityId(), reading.getTimestamp());
        KwhValue delta = reading.getKwhValue().subtract(expected);
        return delta.isGreaterThan(baseline.getToleranceThreshold());
    }

    public static KwhValue calculateDelta(EnergyReading reading, EnergyBaseline baseline) {
        if (reading == null) throw new InvalidDomainStateException("La lectura es obligatoria para calcular delta");
        if (baseline == null) throw new InvalidDomainStateException("La linea base es obligatoria para calcular delta");
        KwhValue expected = baseline.getExpectedFor(reading.getFacilityId(), reading.getTimestamp());
        return reading.getKwhValue().subtract(expected);
    }

    public static AnomalySeverity calculateSeverity(KwhValue delta, EnergyBaseline baseline) {
        if (delta == null) throw new InvalidDomainStateException("El delta es obligatorio para calcular severidad");
        if (baseline == null) throw new InvalidDomainStateException("La linea base es obligatoria para calcular severidad");
        double threshold = baseline.getToleranceThreshold().getValue();
        if (threshold == 0) return AnomalySeverity.CRITICAL;
        double ratio = delta.getValue() / threshold;
        if (ratio > 3.0) return AnomalySeverity.CRITICAL;
        if (ratio > 1.5) return AnomalySeverity.WARNING;
        return AnomalySeverity.LOW;
    }
}
