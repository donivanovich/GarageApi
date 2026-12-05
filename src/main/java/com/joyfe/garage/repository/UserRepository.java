package com.joyfe.garage.repository;

import com.joyfe.garage.model.User;

import java.util.Optional;

public interface UserRepository extends Repository<User, Long> {

    Long nextId();

    Optional<User> findByUsername(String username);
}
