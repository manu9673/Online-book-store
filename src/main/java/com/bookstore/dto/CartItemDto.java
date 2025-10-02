package com.bookstore.dto;

public class CartItemDto {

    private Long id;         // cart item ID
    private Long bookId;     // associated book ID
    private int quantity;    // quantity of the book

    public CartItemDto() {
    }

    public CartItemDto(Long id, Long bookId, int quantity) {
        this.id = id;
        this.bookId = bookId;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
