package com.example.repository;

import com.example.entities.LibraryItem;
import org.springframework.stereotype.Repository;

@Repository
public class LibraryItemRepository extends GenericRepository<LibraryItem> implements GenericInterface<LibraryItem> {

    @Override
    public LibraryItem update(Long id, LibraryItem item) {
        LibraryItem i = storage.get(id);
        if (i == null) throw new RuntimeException("Item not found");

        i.setTitle(item.getTitle());
        i.setCategory(item.getCategory());
        i.setAccessLevel(item.getAccessLevel());
        i.setItemStatus(item.getItemStatus());
        i.setPublicationYear(item.getPublicationYear());

        return i;
    }
}