package com.example.repository;

import com.example.entities.Borrow;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class BorrowRepository extends GenericRepository<Borrow> implements GenericInterface<Borrow> {

    @Override
    public Borrow update(Long id, Borrow borrow) {
        Borrow b = storage.get(id);
        if (b == null) throw new RuntimeException("Borrow not found");

        b.setBorrowDate(borrow.getBorrowDate());
        b.setReturnDate(borrow.getReturnDate());
        b.setReturned(borrow.isReturned());
        b.setItem(borrow.getItem());
        b.setUser(borrow.getUser());

        return b;
    }
}