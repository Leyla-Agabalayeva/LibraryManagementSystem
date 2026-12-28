package com.example.entities;

import com.example.enums.AccessLevel;
import com.example.enums.Category;
import com.example.enums.ItemStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Magazine extends LibraryItem{
    private int number;
    public Magazine(String title, Category category, AccessLevel accessLevel, ItemStatus itemStatus, int publicationYear, int number) {
        super(title, category, accessLevel, itemStatus, publicationYear);
        this.number = number;
    }
//    public int getNumber() {
//        return number;
//    }
//
//    public void setNumber(int number) {
//        this.number = number;
//    }
}
