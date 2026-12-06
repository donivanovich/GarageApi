package com.joyfe.garage.service;

import com.joyfe.garage.dto.CarRequest;
import com.joyfe.garage.dto.CarResponse;
import com.joyfe.garage.exception.CarNotFoundException;
import com.joyfe.garage.exception.InvalidCarYearException;
import com.joyfe.garage.exception.UserNotFoundException;
import com.joyfe.garage.mapper.CarMapper;
import com.joyfe.garage.model.Car;
import com.joyfe.garage.model.CarCategory;
import com.joyfe.garage.model.User;
import com.joyfe.garage.repository.CarRepository;
import com.joyfe.garage.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

// Reglas de negocio de los coches. Recibe y devuelve DTOs; no sabe nada de HTTP.
@Service
public class CarService {

    private static final Logger log = LoggerFactory.getLogger(CarService.class);
    private static final int MIN_YEAR = 1900;
    private static final int MAX_YEAR = 2026;

    private final CarRepository carRepository;
    private final UserRepository userRepository;
    private final CarMapper carMapper;

    public CarService(CarRepository carRepository, UserRepository userRepository, CarMapper carMapper) {
        this.carRepository = carRepository;
        this.userRepository = userRepository;
        this.carMapper = carMapper;
    }

    public List<CarResponse> findAll(CarCategory category) {
        return carRepository.findAll().stream()
                .filter(car -> category == null || car.category() == category)
                .map(this::toResponse)
                .toList();
    }

    public CarResponse findById(Long id) {
        return toResponse(getCar(id));
    }

    public List<CarResponse> findByUserId(Long userId) {
        User owner = getOwner(userId);
        return carRepository.findByUserId(userId).stream()
                .map(car -> carMapper.toResponse(car, owner))
                .toList();
    }

    public int countByUserId(Long userId) {
        return carRepository.findByUserId(userId).size();
    }

    public CarResponse create(CarRequest request) {
        User owner = getOwner(request.userId());
        if (request.year() < MIN_YEAR || request.year() > MAX_YEAR) {
            throw new InvalidCarYearException(request.year());
        }
        Car saved = carRepository.save(carMapper.toEntity(carRepository.nextId(), request));
        log.info("Coche publicado: {} {} ({}) por {}", saved.brand(), saved.model(), saved.year(), owner.username());
        return carMapper.toResponse(saved, owner);
    }

    public void delete(Long id) {
        if (!carRepository.deleteById(id)) {
            throw new CarNotFoundException(id);
        }
        log.info("Coche borrado: id={}", id);
    }

    private Car getCar(Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new CarNotFoundException(id));
    }

    private User getOwner(Long userId) {
        if (userId == null) {
            throw new UserNotFoundException(null);
        }
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
    }

    private CarResponse toResponse(Car car) {
        return carMapper.toResponse(car, getOwner(car.userId()));
    }
}
