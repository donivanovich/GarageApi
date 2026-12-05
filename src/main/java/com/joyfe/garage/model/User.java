package com.joyfe.garage.model;

// Recurso principal: persona registrada en el foro de coches.
public record User(Long id, String username, String city, int age, DriverLevel level, boolean verified) {
}
