package com.joyfe.garage.repository;

import com.joyfe.garage.model.Car;

import java.util.List;

public interface CarRepository extends Repository<Car, Long> {

    Long nextId();

    List<Car> findByUserId(Long userId);
}
