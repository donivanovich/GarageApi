package com.joyfe.garage.repository;

import com.joyfe.garage.model.Car;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

// Implementación en memoria segura con varios hilos: ConcurrentHashMap y AtomicLong.
@Repository
public class InMemoryCarRepository implements CarRepository {

    private final Map<Long, Car> cars = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public Car save(Car car) {
        cars.put(car.id(), car);
        return car;
    }

    @Override
    public Optional<Car> findById(Long id) {
        return Optional.ofNullable(cars.get(id));
    }

    // ConcurrentHashMap no guarda el orden de inserción: ordenamos por id
    @Override
    public List<Car> findAll() {
        return cars.values().stream()
                .sorted(Comparator.comparing(Car::id))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return cars.remove(id) != null;
    }

    @Override
    public int count() {
        return cars.size();
    }

    @Override
    public List<Car> findByUserId(Long userId) {
        return findAll().stream()
                .filter(car -> car.userId().equals(userId))
                .toList();
    }
}
