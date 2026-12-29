package com.example.repository.interfaces;

import com.example.entities.Borrow;

import java.util.List;
import java.util.Optional;

public interface BorrowInterface {
    Borrow save(Borrow borrow);

    Optional<Borrow> findById(Long id);

    List<Borrow> findAll();

    void deleteById(Long id);

    Borrow update(Long id, Borrow borrow);
}
