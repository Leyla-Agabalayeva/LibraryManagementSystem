package com.example.entities;

import com.example.repository.Identifiable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Borrow  implements Identifiable {
    private Long id;
    private LibraryItem item;
    private User user;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private boolean returned;

    public Borrow(LibraryItem item, User user, LocalDate borrowDate, LocalDate returnDate, boolean returned) {
        this.borrowDate = borrowDate;
        this.item = item;
        this.returnDate = returnDate;
        this.returned = returned;
        this.user = user;
    }
}