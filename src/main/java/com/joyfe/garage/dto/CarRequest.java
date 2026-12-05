package com.joyfe.garage.dto;

import com.joyfe.garage.model.CarCategory;

// Datos que envía el cliente para publicar un coche (incluye el userId del propietario).
public record CarRequest(String brand, String model, CarCategory category,
                         int year, int horsepower, Long userId) {
}
