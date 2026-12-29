package com.example.repository;

import com.example.entities.User;
import com.example.repository.interfaces.UserInterface;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class UserRepository implements UserInterface {
    private Map<Long, User> users = new HashMap<>();
    private Long nextId = 1L;
    ;

    @Override
    public User save(User user) {
        user.setId(nextId);
        users.put(user.getId(), user);
        nextId++;
        return user;
    }

    @Override
    public Optional<User> findById(Long id) {
        return Optional.ofNullable(users.get(id));
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }

    public void deleteById(Long id) {
        users.remove(id);
    }

    @Override
    public User update(Long id, User user) {
        User u = users.get(id);
        if (u == null) throw new RuntimeException("User not found");

        u.setName(user.getName());
        u.setSurname(user.getSurname());
        u.setEmail(user.getEmail());
        u.setRole(user.getRole());

        return u;
    }
}
