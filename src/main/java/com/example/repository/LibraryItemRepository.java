package com.example.repository;

import com.example.entities.LibraryItem;
import com.example.entities.User;
import com.example.repository.interfaces.LibraryItemInterface;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class LibraryItemRepository implements LibraryItemInterface {
    private List<LibraryItem> items = new ArrayList<>();
    private Long nextId = 1L;

    @Override
    public LibraryItem save(LibraryItem item) {
        item.setId(nextId);
        items.add(item);
        nextId++;
        return item;
    }

    @Override
    public Optional<LibraryItem> findById(Long id) {
        for (LibraryItem item : items) {
            if (item.getId().equals(id)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<LibraryItem> findAll() {
        return items;
    }

    @Override
    public void deleteById(Long id) {
        items.removeIf(item -> item.getId().equals(id));
    }

    @Override
    public LibraryItem update(Long id, LibraryItem item) {
        for (LibraryItem i : items) {
            if (i.getId().equals(id)) {
                i.setTitle(item.getTitle());
                i.setCategory(item.getCategory());
                i.setAccessLevel(item.getAccessLevel());
                i.setItemStatus(item.getItemStatus());
                i.setPublicationYear(item.getPublicationYear());
                return i;
            }
        }
        throw new RuntimeException("Item not found");

    }

}

