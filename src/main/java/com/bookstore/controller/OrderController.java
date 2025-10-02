package com.bookstore.controller;

import com.bookstore.dto.BookDto;
import com.bookstore.dto.OrderDto;
import com.bookstore.entity.Order;
import com.bookstore.entity.User;
import com.bookstore.service.CartService;
import com.bookstore.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private CartService cartService;

    // ✅ Show checkout page with cart items
    @GetMapping("/checkout")
    public String checkoutPage(Model model, HttpSession session) {
        List<BookDto> cartItems = cartService.getCartItems(session);
        double totalPrice = cartService.getTotalPrice(session);

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("totalPrice", totalPrice);
        return "checkout"; // templates/checkout.html
    }

    // ✅ API to place order via JSON (optional)
    @PostMapping("/api/orders")
    @ResponseBody
    public ResponseEntity<Order> placeOrder(@RequestBody OrderDto dto) {
        return ResponseEntity.ok(orderService.placeOrder(dto));
    }

    // ✅ API to fetch all orders for a user
    @GetMapping("/api/orders/{userId}")
    @ResponseBody
    public ResponseEntity<List<Order>> getOrders(@PathVariable Long userId) {
        return ResponseEntity.ok(orderService.getUserOrders(userId));
    }

    // ✅ Place order via form submission (from checkout page)
    @PostMapping("/place-order")
    public String placeOrder(@ModelAttribute OrderDto dto, HttpSession session, Model model) {
        // Get logged-in user from session
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null || user.getId() == null) {
            model.addAttribute("message", "You must be logged in to place an order.");
            return "order-confirmation";
        }

        dto.setUserId(user.getId());

        // Add cart items and total price to the DTO
        List<BookDto> cartItems = cartService.getCartItems(session);
        double totalPrice = cartService.getTotalPrice(session);
        dto.setItems(cartItems);
        dto.setTotalPrice(totalPrice);

        // Place the order
        orderService.placeOrder(dto);

        // Clear cart after placing order
        session.removeAttribute("cartItems");

        // Send success message to confirmation page
        model.addAttribute("message", "Thank you for your order!");
        return "order-confirmation"; // templates/order-confirmation.html
    }
}
