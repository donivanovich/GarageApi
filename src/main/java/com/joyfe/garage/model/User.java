package com.joyfe.garage.model;

public record User(
    Long id, 
    String username, 
    String city, 
    int age, 
    DriverLevel level, 
    boolean verified) {
}
