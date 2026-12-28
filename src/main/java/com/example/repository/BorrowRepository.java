package com.example.repository;

import com.example.entities.Borrow;
import com.example.repository.interfaces.BorrowInterface;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
@Repository
public class BorrowRepository implements BorrowInterface {
    private List<Borrow> borrowing = new ArrayList<>();
    private Long nextId = 1L;
    @Override
    public Borrow save(Borrow borrow) {
        borrow.setId(nextId);
        borrowing.add(borrow);
        nextId++;
        return borrow;
    }

    @Override
    public Optional<Borrow> findById(Long id) {
        for(Borrow borrow:borrowing) {
            if(borrow.getId().equals(id)){return  Optional.of(borrow);}}
        return Optional.empty();
    }


@Override
public List<Borrow> findAll() {
    return borrowing;
}

@Override
public void deleteById(Long id) {
    borrowing.removeIf(borrow -> borrow.getId().equals(id));
}}
