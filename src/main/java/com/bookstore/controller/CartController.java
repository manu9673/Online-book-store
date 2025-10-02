package com.bookstore.controller;

import com.bookstore.dto.BookDto;
import com.bookstore.service.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    @Autowired
    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Show the cart page
    @GetMapping
    public String showCart(Model model, HttpSession session) {
        model.addAttribute("cartItems", cartService.getCartItems(session));
        model.addAttribute("totalPrice", cartService.getTotalPrice(session));
        return "cart"; // Return cart.html Thymeleaf template
    }

    // Add a book to the cart
    @PostMapping("/add/{bookId}")
    public String addToCart(@PathVariable Long bookId, HttpSession session) {
        cartService.addToCart(bookId, session);
        return "redirect:/cart";
    }

    // Remove a book from the cart
    @PostMapping("/remove/{bookId}")
    public String removeFromCart(@PathVariable Long bookId, HttpSession session) {
        cartService.removeFromCart(bookId, session);
        return "redirect:/cart";
    }
}
