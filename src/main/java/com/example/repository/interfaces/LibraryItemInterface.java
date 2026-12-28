package com.example.repository.interfaces;

import com.example.entities.LibraryItem;

import java.util.List;
import java.util.Optional;
public interface LibraryItemInterface {
LibraryItem save(LibraryItem item);
Optional<LibraryItem> findById(Long id);
List<LibraryItem> findAll();
void deleteById(Long id);
}
