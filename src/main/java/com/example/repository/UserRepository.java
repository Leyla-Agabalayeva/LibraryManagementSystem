package com.example.repository;

import com.example.entities.User;
import com.example.repository.interfaces.UserInterface;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository implements UserInterface {
    private List<User> users = new ArrayList<>();
    private Long nextId = 1L;
    ;

    @Override
    public User save(User user) {
        user.setId(nextId);
        users.add(user);
        nextId++;
        return user;
    }

    @Override
    public Optional<User> findById(Long id) {
        for (User user : users) {
            if (user.getId().equals(id)) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<User> findAll() {
        return users;
    }

    @Override
    public void deleteById(Long id) {
        users.removeIf(user -> user.getId().equals(id));
    }

    @Override
    public User update(Long id, User user) {
        for (User u : users) {
            if (u.getId().equals(id)) {
                u.setName(user.getName());
                u.setSurname(user.getSurname());
                u.setEmail(user.getEmail());
                u.setRole(user.getRole());
                return u;
            }
        }
        throw new RuntimeException("User not found");
    }
}
