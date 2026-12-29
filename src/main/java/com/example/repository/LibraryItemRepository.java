package com.example.repository;

import com.example.entities.LibraryItem;
import com.example.entities.User;
import com.example.repository.interfaces.LibraryItemInterface;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class LibraryItemRepository implements LibraryItemInterface {
    private Map<Long,LibraryItem> items = new HashMap<>();
    private Long nextId = 1L;

    @Override
    public LibraryItem save(LibraryItem item) {
        item.setId(nextId);
        items.put(item.getId(),item);
        nextId++;
        return item;
    }

    @Override
    public Optional<LibraryItem> findById(Long id) {

        return Optional.ofNullable(items.get(id));
    }

    @Override
    public List<LibraryItem> findAll() {
        return new ArrayList<>( items.values());
    }

    @Override
    public void deleteById(Long id) {
        items.remove(id);
    }

    @Override
    public LibraryItem update(Long id, LibraryItem item) {
        LibraryItem i = items.get(id);
        if (i == null) throw new RuntimeException("Item not found");

        i.setTitle(item.getTitle());
        i.setCategory(item.getCategory());
        i.setAccessLevel(item.getAccessLevel());
        i.setItemStatus(item.getItemStatus());
        i.setPublicationYear(item.getPublicationYear());

        return i;
    }

}

