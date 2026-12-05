package com.joyfe.garage.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class UserHasCarsException extends GarageException {

    public UserHasCarsException(Long userId, int carCount) {
        super("El usuario " + userId + " tiene " + carCount + " coche(s) publicado(s) y no se puede borrar");
    }
}
