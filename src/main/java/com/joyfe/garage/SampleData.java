package com.joyfe.garage;

import com.joyfe.garage.model.Car;
import com.joyfe.garage.model.CarCategory;
import com.joyfe.garage.model.DriverLevel;
import com.joyfe.garage.model.User;
import com.joyfe.garage.repository.CarRepository;
import com.joyfe.garage.repository.UserRepository;

public final class SampleData {

    private SampleData() {
    }

    public static void load(UserRepository users, CarRepository cars) {
        User carlos = users.save(new User(users.nextId(), "carlos_gt", "Madrid", 29, DriverLevel.ENTHUSIAST, true));
        User elena = users.save(new User(users.nextId(), "elena_jdm", "Barcelona", 26, DriverLevel.COLLECTOR, true));
        User marcos = users.save(new User(users.nextId(), "marcos_v8", "Valencia", 35, DriverLevel.MECHANIC, true));
        User lucia = users.save(new User(users.nextId(), "lucia_ev", "Sevilla", 24, DriverLevel.BEGINNER, false));
        users.save(new User(users.nextId(), "diego_rally", "Bilbao", 31, DriverLevel.ENTHUSIAST, false));

        cars.save(new Car(cars.nextId(), "Mazda", "MX-5 Miata", CarCategory.SPORTS, 1998, 140, carlos.id()));
        cars.save(new Car(cars.nextId(), "Porsche", "911 Carrera", CarCategory.SPORTS, 2021, 385, carlos.id()));
        cars.save(new Car(cars.nextId(), "BMW", "M3 E46", CarCategory.CLASSIC, 2003, 343, carlos.id()));
        cars.save(new Car(cars.nextId(), "Nissan", "Skyline GT-R R34", CarCategory.CLASSIC, 1999, 280, elena.id()));
        cars.save(new Car(cars.nextId(), "Toyota", "GR Yaris", CarCategory.SPORTS, 2023, 261, elena.id()));
        cars.save(new Car(cars.nextId(), "Alfa Romeo", "Giulia Quadrifoglio", CarCategory.SEDAN, 2020, 510, marcos.id()));
        cars.save(new Car(cars.nextId(), "Land Rover", "Defender 110", CarCategory.SUV, 2022, 300, marcos.id()));
        cars.save(new Car(cars.nextId(), "Tesla", "Model 3", CarCategory.SEDAN, 2024, 283, lucia.id()));
    }
}
