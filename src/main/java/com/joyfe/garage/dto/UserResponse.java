package com.joyfe.garage.dto;

import com.joyfe.garage.model.DriverLevel;

// Datos de un usuario que devuelve la API.
public record UserResponse(Long id, String username, String city, int age, DriverLevel level, boolean verified) {
}
