package com.joyfe.garage.exception;

// Excepción base del dominio. Es unchecked (hereda de RuntimeException).
public abstract class GarageException extends RuntimeException {

    protected GarageException(String message) {
        super(message);
    }
}
