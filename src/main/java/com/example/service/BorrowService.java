package com.example.service;

import com.example.entities.Borrow;
import com.example.entities.LibraryItem;
import com.example.entities.User;
import com.example.enums.ItemStatus;
import com.example.repository.interfaces.BorrowInterface;
import com.example.repository.interfaces.LibraryItemInterface;
import com.example.repository.interfaces.UserInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor

public class BorrowService {
    private final BorrowInterface borrowRepository;
    private final UserInterface userRepository;
    private final LibraryItemInterface libraryItemRepository;

    public Borrow create(Borrow borrow) {
        Long itemId = borrow.getItem().getId();
        Long userId = borrow.getUser().getId();

        LibraryItem item = libraryItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item not found"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (item.getItemStatus() != ItemStatus.AVAILABLE) {
            throw new RuntimeException("Item is not available");
        }

        item.setItemStatus(ItemStatus.BORROWED);
        libraryItemRepository.save(item);

        borrow.setItem(item);
        borrow.setUser(user);
        return borrowRepository.save(borrow);
    }

    public List<Borrow> getAllBorrow() {
        return borrowRepository.findAll();
    }

    public Optional<Borrow> getById(Long id) {

        return borrowRepository.findById(id);
    }

    public void deleteById(Long id) {
        Borrow borrow = borrowRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Borrow not found"));
        LibraryItem item = borrow.getItem();
        item.setItemStatus(ItemStatus.AVAILABLE);
        libraryItemRepository.save(item);
        borrowRepository.deleteById(id);
    }
    public  Borrow update(Long id,Borrow borrow){
        return borrowRepository.update(id, borrow);
    }


}
