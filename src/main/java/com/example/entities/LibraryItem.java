package com.example.entities;

import com.example.enums.AccessLevel;
import com.example.enums.Category;
import com.example.enums.ItemStatus;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Book.class, name = "Book"),
        @JsonSubTypes.Type(value = Magazine.class, name = "Magazine"),
        @JsonSubTypes.Type(value = Newspaper.class, name = "Newspaper")})
@AllArgsConstructor
@NoArgsConstructor
@Data
public abstract class LibraryItem {
    private Long id;
    private String title;
    private Category category;
    private AccessLevel accessLevel;
    private ItemStatus itemStatus;
    private int publicationYear;
    public LibraryItem(String title, Category category,AccessLevel accessLevel,ItemStatus itemStatus,int publicationYear){
        this.title=title;
        this.category=category;
        this.itemStatus=itemStatus;
        this.accessLevel=accessLevel;
        this.publicationYear=publicationYear;
    }

//    public AccessLevel getAccessLevel() {
//        return accessLevel;
//    }
//
//    public void setAccessLevel(AccessLevel accessLevel) {
//        this.accessLevel = accessLevel;
//    }
//
//    public Category getCategory() {
//        return category;
//    }
//
//    public void setCategory(Category category) {
//        this.category = category;
//    }
//
//    public ItemStatus getItemStatus() {
//        return itemStatus;
//    }
//
//    public void setItemStatus(ItemStatus itemStatus) {
//        this.itemStatus = itemStatus;
//    }
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getTitle() {
//        return title;
//    }
//
//    public void setTitle(String title) {
//        this.title = title;
//    }
//
//    public int getPublicationYear() {
//        return publicationYear;
//    }
//
//    public void setPublicationYear(int publicationYear) {
//        this.publicationYear = publicationYear;
//    }
}
