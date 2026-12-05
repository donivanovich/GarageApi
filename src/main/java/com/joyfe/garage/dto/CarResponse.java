package com.joyfe.garage.dto;

import com.joyfe.garage.model.CarCategory;

// Respuesta de un coche: añade el username del propietario, que no está en el modelo Car.
public record CarResponse(Long id, String brand, String model, CarCategory category,
                          int year, int horsepower, Long userId, String username) {
}
