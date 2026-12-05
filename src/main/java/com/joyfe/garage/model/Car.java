package com.joyfe.garage.model;

// Recurso secundario: coche subido por un usuario (guarda su userId).
public record Car(Long id, String brand, String model, CarCategory category,
                  int year, int horsepower, Long userId) {
}
