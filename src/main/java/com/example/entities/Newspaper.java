package com.example.entities;

import com.example.enums.AccessLevel;
import com.example.enums.Category;
import com.example.enums.ItemStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Newspaper extends LibraryItem {
    private LocalDate publicationDate;
    public Newspaper(String title, Category category, AccessLevel accessLevel, ItemStatus itemStatus, int publicationYear, LocalDate publicationDate) {
        super(title, category, accessLevel, itemStatus, publicationYear);
        this.publicationDate = publicationDate;
    }

//    public LocalDate getPublicationDate() {
//        return publicationDate;
//    }
//
//    public void setPublicationDate(LocalDate publicationDate) {
//        this.publicationDate = publicationDate;
//    }
}
