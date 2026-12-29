package com.example.entities;

import com.example.enums.AccessLevel;
import com.example.enums.Category;
import com.example.enums.ItemStatus;
import com.example.repository.Identifiable;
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
public abstract class LibraryItem implements Identifiable {
    private Long id;
    private String title;
    private Category category;
    private AccessLevel accessLevel;
    private ItemStatus itemStatus;
    private int publicationYear;

    public LibraryItem(String title, Category category, AccessLevel accessLevel, ItemStatus itemStatus, int publicationYear) {
        this.title = title;
        this.category = category;
        this.itemStatus = itemStatus;
        this.accessLevel = accessLevel;
        this.publicationYear = publicationYear;
    }

}
