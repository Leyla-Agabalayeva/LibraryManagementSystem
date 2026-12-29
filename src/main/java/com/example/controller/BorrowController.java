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
@RequestMapping("/borrows")
public class BorrowController {
    private final BorrowService borrowService;

    @PostMapping()
    public Borrow createBorrow(@RequestBody Borrow borrow) {
        return borrowService.create(borrow);
    }

    @GetMapping()
    public List<Borrow> getAllBorrows() {
        return borrowService.getAllBorrow();
    }

    @GetMapping("/{id}")
    public Optional<Borrow> getBorrowById(@PathVariable Long id) {
        return borrowService.getById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteBorrow(@PathVariable Long id) {
        borrowService.deleteById(id);
    }
    @PutMapping("/{id}")
    public Borrow updateBorrow(@PathVariable Long id, @RequestBody Borrow borrow) {
        return borrowService.update(id, borrow);
    }
}
