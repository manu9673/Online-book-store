package com.bookstore.dto;

import java.util.List;

public class OrderDto {

    private Long userId;
    private List<CartItemDto> cartItems;
    
    private List<BookDto> items;     // ✅ Add this field
    private double totalPrice;

    public OrderDto() {
    }

    public OrderDto(Long userId, List<CartItemDto> cartItems) {
        this.userId = userId;
        this.cartItems = cartItems;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<CartItemDto> getCartItems() {
        return cartItems;
    }

    public void setCartItems(List<CartItemDto> cartItems) {
        this.cartItems = cartItems;
    }
    
    public List<BookDto> getItems() {
        return items;
    }

    public void setItems(List<BookDto> items) {
        this.items = items;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
}
