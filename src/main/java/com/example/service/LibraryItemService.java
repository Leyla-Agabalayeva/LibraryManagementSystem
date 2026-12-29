package com.example.service;

import com.example.entities.LibraryItem;
import com.example.enums.AccessLevel;
import com.example.enums.Role;
import com.example.repository.interfaces.LibraryItemInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class LibraryItemService {
    private final LibraryItemInterface libraryItemRepository;

    public LibraryItem create(LibraryItem libraryItem) {
        return libraryItemRepository.save(libraryItem);
    }

    public List<LibraryItem> getAllItems(Role role) {
        List<LibraryItem> allItems = libraryItemRepository.findAll();
        List<LibraryItem> allowedItems = new ArrayList<>();

        for (LibraryItem item : allItems) {
            if (hasAccess(role, item.getAccessLevel())) {
                allowedItems.add(item);
            }
        }
        return allowedItems;
    }

    public Optional<LibraryItem> getItemById(Long id, Role role) {
        Optional<LibraryItem> item = libraryItemRepository.findById(id);

        if (item.isPresent() && hasAccess(role, item.get().getAccessLevel())) {
            return item;
        }
        return Optional.empty();
    }

    public void deleteItem(Long id) {
        libraryItemRepository.deleteById(id);
    }

    public boolean hasAccess(Role role, AccessLevel accessLevel) {
        if (accessLevel == AccessLevel.PUBLIC) {
            return true;
        }
        if (role == Role.DIRECTOR) {
            return true;
        }
        if (role == Role.LIBRARIAN && accessLevel == AccessLevel.STAFF) {
            return true;
        }
        return false;
    }

    public LibraryItem update(Long id, LibraryItem libraryItem) {
        return libraryItemRepository.update(id, libraryItem);
    }
}

