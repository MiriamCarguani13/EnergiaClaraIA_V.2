package com.energiaclara.core.domain.shared;

public final class InvalidDomainStateException extends DomainException {
    public InvalidDomainStateException(String message) {
        super(message);
    }
}
