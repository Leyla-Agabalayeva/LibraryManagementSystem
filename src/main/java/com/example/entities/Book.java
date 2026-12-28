package com.example.entities;
import com.example.enums.AccessLevel;
import com.example.enums.Category;
import com.example.enums.ItemStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book extends LibraryItem {

private String author;
private int pages;

//public Book(){}
    public Book(String title, Category category,AccessLevel accessLevel,ItemStatus itemStatus,int publicationYear,String author,int pages){
    super(title, category, accessLevel, itemStatus, publicationYear);
    this.author=author;
    this.pages=pages;
    }
//
//    public String getAuthor() {
//        return author;
//    }
//
//    public void setAuthor(String author) {
//        this.author = author;
//    }
//
//    public int getPages() {
//        return pages;
//    }
//
//    public void setPages(int pages) {
//        this.pages = pages;
//    }
}
