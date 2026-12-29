package com.example.repository;

import com.example.entities.User;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository extends GenericRepository<User> implements GenericInterface<User> {

    @Override
    public User update(Long id, User user) {
        User u = storage.get(id);
        if (u == null) throw new RuntimeException("User not found");

        u.setName(user.getName());
        u.setSurname(user.getSurname());
        u.setEmail(user.getEmail());
        u.setRole(user.getRole());

        return u;
    }
}