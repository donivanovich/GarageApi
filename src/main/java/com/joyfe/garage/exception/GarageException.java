package com.joyfe.garage.exception;

public abstract class GarageException extends RuntimeException {

    protected GarageException(String message) {
        super(message);
    }
}
