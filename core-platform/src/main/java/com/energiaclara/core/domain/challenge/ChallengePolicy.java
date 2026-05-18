package com.energiaclara.core.domain.challenge;

import com.energiaclara.core.domain.energy.KwhValue;
import com.energiaclara.core.domain.shared.InvalidDomainStateException;

public final class ChallengePolicy {
    private ChallengePolicy() {
    }

    public static boolean isCompleted(KwhTarget target, KwhValue savedKwh) {
        if (target == null) throw new InvalidDomainStateException("La meta es obligatoria para evaluar el reto");
        if (savedKwh == null) throw new InvalidDomainStateException("El ahorro es obligatorio para evaluar el reto");
        return savedKwh.getValue() >= target.getValue().getValue();
    }

    public static int calculateProgressPercentage(KwhTarget target, KwhValue savedKwh) {
        if (target == null) throw new InvalidDomainStateException("La meta es obligatoria para calcular progreso");
        if (savedKwh == null) throw new InvalidDomainStateException("El ahorro es obligatorio para calcular progreso");
        double progress = savedKwh.getValue() / target.getValue().getValue();
        return Math.min(100, (int) Math.floor(progress * 100));
    }
}
