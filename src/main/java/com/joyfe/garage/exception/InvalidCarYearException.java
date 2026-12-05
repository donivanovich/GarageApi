package com.joyfe.garage.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidCarYearException extends GarageException {

    public InvalidCarYearException(int year) {
        super("El año del coche debe estar entre 1900 y 2026: " + year);
    }
}
