package com.example.repository;

import com.example.entities.Borrow;
import com.example.entities.LibraryItem;
import com.example.repository.interfaces.BorrowInterface;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class BorrowRepository implements BorrowInterface {
    private Map<Long, Borrow> borrowing = new HashMap<>();
    private Long nextId = 1L;

    @Override
    public Borrow save(Borrow borrow) {
        borrow.setId(nextId);
        borrowing.put(borrow.getId(), borrow);
        nextId++;
        return borrow;
    }

    @Override
    public Optional<Borrow> findById(Long id) {
        return Optional.ofNullable(borrowing.get(id));
    }

    @Override
    public List<Borrow> findAll() {
        return new ArrayList<>(borrowing.values());
    }

    @Override
    public void deleteById(Long id) {
        borrowing.remove(id);
    }

    @Override
    public Borrow update(Long id, Borrow borrow) {
        Borrow b = borrowing.get(id);
        if (b == null) throw new RuntimeException("Borrow not found");

        b.setBorrowDate(borrow.getBorrowDate());
        b.setReturnDate(borrow.getReturnDate());
        b.setReturned(borrow.isReturned());
        b.setItem(borrow.getItem());
        b.setUser(borrow.getUser());

        return b;
    }
}