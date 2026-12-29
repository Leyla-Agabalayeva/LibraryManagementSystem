package com.example.service;

import com.example.entities.Borrow;
import com.example.entities.User;
import com.example.repository.GenericInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final GenericInterface<User> userRepository;

    public User create(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public User update(Long id, User user) {
        return userRepository.update(id, user);
    }
}
