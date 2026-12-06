package com.joyfe.garage.service;

import com.joyfe.garage.dto.CarResponse;
import com.joyfe.garage.dto.UserRequest;
import com.joyfe.garage.dto.UserResponse;
import com.joyfe.garage.exception.UserAlreadyExistsException;
import com.joyfe.garage.exception.UserHasCarsException;
import com.joyfe.garage.exception.UserNotFoundException;
import com.joyfe.garage.mapper.UserMapper;
import com.joyfe.garage.model.User;
import com.joyfe.garage.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

// Reglas de negocio de los usuarios. Recibe y devuelve DTOs; no sabe nada de HTTP.
@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    private final CarService carService;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, CarService carService, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.carService = carService;
        this.userMapper = userMapper;
    }

    public List<UserResponse> findAll() {
        return userRepository.findAll().stream()
                .map(userMapper::toResponse)
                .toList();
    }

    public UserResponse findById(Long id) {
        return userMapper.toResponse(getUser(id));
    }

    public List<CarResponse> carsOf(Long id) {
        return carService.findByUserId(id);
    }

    public UserResponse create(UserRequest request) {
        if (userRepository.findByUsername(request.username()).isPresent()) {
            throw new UserAlreadyExistsException(request.username());
        }
        User saved = userRepository.save(userMapper.toEntity(userRepository.nextId(), request));
        log.info("Alta de usuario: {} (id={})", saved.username(), saved.id());
        return userMapper.toResponse(saved);
    }

    public UserResponse replace(Long id, UserRequest request) {
        getUser(id);
        userRepository.findByUsername(request.username())
                .filter(existing -> !existing.id().equals(id))
                .ifPresent(existing -> {
                    throw new UserAlreadyExistsException(request.username());
                });
        User updated = userRepository.save(userMapper.toEntity(id, request));
        log.info("Usuario actualizado: {} (id={})", updated.username(), updated.id());
        return userMapper.toResponse(updated);
    }

    public void delete(Long id) {
        getUser(id);
        int carCount = carService.countByUserId(id);
        if (carCount > 0) {
            throw new UserHasCarsException(id, carCount);
        }
        userRepository.deleteById(id);
        log.info("Baja de usuario: id={}", id);
    }

    private User getUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }
}
