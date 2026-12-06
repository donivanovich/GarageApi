package com.joyfe.garage.dto;

import com.joyfe.garage.model.CarCategory;

public record CarResponse(
    Long id,
    String brand,
    String model,
    CarCategory category,
    int year,
    int horsepower,
    Long userId,
    String username) {
}
