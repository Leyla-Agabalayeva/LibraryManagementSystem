package com.example.repository;

import java.util.*;

public abstract class GenericRepository<T extends Identifiable> {
    protected Map<Long, T> storage = new HashMap<>();
    protected Long nextId = 1L;

    public T save(T entity) {
        entity.setId(nextId);
        storage.put(entity.getId(), entity);
        nextId++;
        return entity;
    }

    public Optional<T> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }

    public void deleteById(Long id) {
        storage.remove(id);
    }
}
