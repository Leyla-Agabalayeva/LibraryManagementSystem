package com.example.repository.interfaces;

import com.example.entities.User;

import java.util.List;
import java.util.Optional;

public interface UserInterface {
    User save(User user);

    Optional<User> findById(Long id);

    List<User> findAll();

    void deleteById(Long id);

    User update(Long id, User user);
}
