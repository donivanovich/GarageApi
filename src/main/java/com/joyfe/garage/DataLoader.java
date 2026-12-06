package com.joyfe.garage;

import com.joyfe.garage.repository.CarRepository;
import com.joyfe.garage.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    private final UserRepository users;
    private final CarRepository cars;

    public DataLoader(UserRepository users, CarRepository cars) {
        this.users = users;
        this.cars = cars;
    }

    @Override
    public void run(ApplicationArguments args) {
        SampleData.load(users, cars);
        log.info("Datos de ejemplo cargados: {} usuarios y {} coches", users.count(), cars.count());
    }
}
