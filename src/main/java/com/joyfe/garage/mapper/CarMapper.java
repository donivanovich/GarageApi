package com.joyfe.garage.mapper;

import com.joyfe.garage.dto.CarRequest;
import com.joyfe.garage.dto.CarResponse;
import com.joyfe.garage.model.Car;
import com.joyfe.garage.model.User;
import org.springframework.stereotype.Component;

@Component
public class CarMapper {

    public Car toEntity(Long id, CarRequest request) {
        return new Car(
            id,
            request.brand(),
            request.model(),
            request.category(),
            request.year(),
            request.horsepower(),
            request.userId());
    }

    public CarResponse toResponse(Car car, User owner) {
        return new CarResponse(
            car.id(),
            car.brand(),
            car.model(),
            car.category(),
            car.year(),
            car.horsepower(),
            car.userId(),
            owner.username());
    }
}
