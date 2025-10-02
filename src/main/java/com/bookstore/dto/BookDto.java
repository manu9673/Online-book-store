package com.bookstore.dto;

import com.bookstore.entity.Book;

public class BookDto {
    private Long id;
    private String title;
    private String author;
    private Double price;
    private String description;
    private String categoryName;
    private Long categoryId;
    private int quantity; // ✅ Added for cart/order processing

    public BookDto() {
    }

    public BookDto(Book book) {
        this.id = book.getId();
        this.title = book.getTitle();
        this.author = book.getAuthor();
        this.price = book.getPrice();
        this.description = book.getDescription();
        this.categoryName = book.getCategory() != null ? book.getCategory().getName() : null;
        this.categoryId = book.getCategory() != null ? book.getCategory().getId() : null;
        this.quantity = 1; // Default quantity (can be overridden later)
    }

    public static BookDto fromEntity(Book book) {
        return new BookDto(book);
    }

    // ✅ Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
