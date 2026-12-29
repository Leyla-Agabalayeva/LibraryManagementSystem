package com.example.controller;

import com.example.entities.LibraryItem;
import com.example.entities.User;
import com.example.enums.Role;
import com.example.service.LibraryItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@RequestMapping("/items")
@RestController
@RequiredArgsConstructor
public class LibraryItemController {
    private final LibraryItemService libraryItemService;

    @PostMapping()
    public LibraryItem createItem(@RequestBody LibraryItem item) {
        return libraryItemService.create(item);
    }

    @GetMapping()
    public List<LibraryItem> getAllItems(@RequestParam Role role) {
        return libraryItemService.getAllItems(role);
    }

    @GetMapping("/{id}")
    public Optional<LibraryItem> getItemById(@PathVariable Long id, @RequestParam Role role) {
        return libraryItemService.getItemById(id, role);
    }

    @DeleteMapping("/{id}")
    public void deleteItem(@PathVariable Long id) {
        libraryItemService.deleteItem(id);
    }

    @PutMapping("/{id}")
    public LibraryItem updateItem(@PathVariable Long id, @RequestBody LibraryItem item) {
        return libraryItemService.update(id, item);
    }


}
