package com.joyfe.garage.dto;

import com.joyfe.garage.model.CarCategory;

public record CarRequest(
    String brand,
    String model,
    CarCategory category,
    int year,
    int horsepower,
    Long userId) {
}
