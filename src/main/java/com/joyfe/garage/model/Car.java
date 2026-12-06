package com.joyfe.garage.model;

public record Car(
    Long id,
    String brand,
    String model,
    CarCategory category,
    int year,
    int horsepower,
    Long userId) {
}
