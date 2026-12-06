package com.joyfe.garage.dto;

import com.joyfe.garage.model.DriverLevel;

public record UserRequest(
    String username,
    String city,
    int age,
    DriverLevel level,
    boolean verified) {
}
