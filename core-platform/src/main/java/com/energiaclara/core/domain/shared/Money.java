package com.energiaclara.core.domain.shared;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.Objects;

public final class Money {
    private final BigDecimal amount;
    private final Currency currency;

    public Money(BigDecimal amount, Currency currency) {
        if (amount == null) throw new InvalidValueObjectException("El monto es obligatorio");
        if (amount.signum() < 0) throw new InvalidValueObjectException("El monto no puede ser negativo: " + amount);
        if (currency == null) throw new InvalidValueObjectException("La moneda es obligatoria");
        this.amount = amount;
        this.currency = currency;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Currency getCurrency() {
        return currency;
    }

    public Money add(Money other) {
        ensureSameCurrency(other);
        return new Money(amount.add(other.amount), currency);
    }

    private void ensureSameCurrency(Money other) {
        if (other == null) throw new InvalidValueObjectException("El monto a comparar es obligatorio");
        if (!currency.equals(other.currency)) throw new InvalidValueObjectException("No se pueden operar monedas distintas");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Money money)) return false;
        return amount.equals(money.amount) && currency.equals(money.currency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount, currency);
    }
}
