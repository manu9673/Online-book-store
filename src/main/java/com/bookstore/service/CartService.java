package com.bookstore.service;

import com.bookstore.dto.BookDto;
import com.bookstore.entity.Book;
import com.bookstore.repository.BookRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class CartService {

    private static final String CART_SESSION_KEY = "cartItems";

    @Autowired
    private BookRepository bookRepository;

    // Retrieve the cart from session
    @SuppressWarnings("unchecked")
    public List<BookDto> getCartItems(HttpSession session) {
        List<BookDto> cart = (List<BookDto>) session.getAttribute(CART_SESSION_KEY);
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute(CART_SESSION_KEY, cart);
        }
        return cart;
    }

    // Add a book to the cart by ID
    public void addToCart(Long bookId, HttpSession session) {
        Book book = bookRepository.findById(bookId).orElse(null);
        if (book != null) {
            List<BookDto> cart = getCartItems(session);
            cart.add(new BookDto(book));
            session.setAttribute(CART_SESSION_KEY, cart);
        }
    }

    // Remove a book from the cart by ID
    public void removeFromCart(Long bookId, HttpSession session) {
        List<BookDto> cart = getCartItems(session);
        Iterator<BookDto> iterator = cart.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getId().equals(bookId)) {
                iterator.remove();
                break;
            }
        }
        session.setAttribute(CART_SESSION_KEY, cart);
    }

    // Calculate total cart price
    public double getTotalPrice(HttpSession session) {
        List<BookDto> cart = getCartItems(session);
        return cart.stream().mapToDouble(BookDto::getPrice).sum();
    }
}
