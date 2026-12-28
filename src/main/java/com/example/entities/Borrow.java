package com.example.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Borrow {
private Long id;
private LibraryItem item;
private User user;
private LocalDate borrowDate;
private LocalDate returnDate;
private boolean returned;
    public  Borrow (LibraryItem item,User user,LocalDate borrowDate,LocalDate returnDate, boolean returned ){
    this.borrowDate=borrowDate;
    this.item=item;
    this.returnDate=returnDate;
    this.returned=returned;
    this.user=user;
    }

//    public void setId(Long id) {
//        id = id;
//    }
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setReturned(boolean returned) {
//        this.returned = returned;
//    }
//
//    public boolean isReturned() {
//        return returned;
//    }
//
//    public void setItem(LibraryItem item) {
//        this.item = item;
//    }
//
//    public LibraryItem getItem() {
//        return item;
//    }
//
//    public void setBorrowDate(LocalDate borrowDate) {
//        this.borrowDate = borrowDate;
//    }
//
//    public LocalDate getBorrowDate() {
//        return borrowDate;
//    }
//    public void setReturnDate(LocalDate returnDate) {
//        this.returnDate = returnDate;
//    }
//    public LocalDate getReturnDate() {
//        return returnDate;
//    }
//
//    public void setUser(User user) {
//        this.user = user;
//    }
//
//    public User getUser() {
//        return user;
//    }
}
