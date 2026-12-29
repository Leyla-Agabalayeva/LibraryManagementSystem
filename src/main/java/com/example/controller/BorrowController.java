package com.example.controller;

import com.example.entities.Borrow;
import com.example.entities.LibraryItem;
import com.example.service.BorrowService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class BorrowController {
    private final BorrowService borrowService;

    @PostMapping("/borrows")
    public Borrow createBorrow(@RequestBody Borrow borrow) {
        return borrowService.create(borrow);
    }

    @GetMapping("/borrows")
    public List<Borrow> getAllBorrows() {
        return borrowService.getAllBorrow();
    }

    @GetMapping("/borrows/{id}")
    public Optional<Borrow> getBorrowById(@PathVariable Long id) {
        return borrowService.getById(id);
    }

    @DeleteMapping("/borrows/{id}")
    public void deleteBorrow(@PathVariable Long id) {
        borrowService.deleteById(id);
    }
    @PutMapping("/borrows/{id}")
    public Borrow updateBorrow(@PathVariable Long id, @RequestBody Borrow borrow) {
        return borrowService.update(id, borrow);
    }
}
