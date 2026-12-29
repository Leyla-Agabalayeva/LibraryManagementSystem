package com.example.repository;

import java.util.List;
import java.util.Optional;

public interface GenericInterface<T extends Identifiable>{
    T save(T entity);

    Optional<T> findById(Long id);

    List<T> findAll();

    void deleteById(Long id);

    T update(Long id, T entity);
}