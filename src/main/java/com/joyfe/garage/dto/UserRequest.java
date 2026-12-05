package com.joyfe.garage.dto;

import com.joyfe.garage.model.DriverLevel;

// Datos que envía el cliente para crear o actualizar un usuario (sin id: lo genera el repositorio).
public record UserRequest(String username, String city, int age, DriverLevel level, boolean verified) {
}
