package com.joyfe.garage.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class UserAlreadyExistsException extends GarageException {

    public UserAlreadyExistsException(String username) {
        super("Ya existe un usuario con el nombre " + username);
    }
}
