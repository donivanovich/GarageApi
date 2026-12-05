package com.joyfe.garage.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class UserNotFoundException extends GarageException {

    public UserNotFoundException(Long id) {
        super("No existe ningún usuario con id " + id);
    }
}
