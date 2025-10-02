package com.bookstore.service;

import com.bookstore.dto.CartItemDto;
import com.bookstore.dto.OrderDto;
import com.bookstore.entity.*;
import com.bookstore.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    public Order placeOrder(OrderDto dto) {
        if (dto.getUserId() == null) {
            throw new IllegalArgumentException("User ID must not be null");
        }

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + dto.getUserId()));

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());

        List<OrderItem> items = new ArrayList<>();
        double total = 0;

        for (CartItemDto cartItemDto : dto.getCartItems()) {
            if (cartItemDto.getBookId() == null) {
                throw new IllegalArgumentException("Book ID in cart item must not be null");
            }

            Book book = bookRepository.findById(cartItemDto.getBookId())
                    .orElseThrow(() -> new RuntimeException("Book not found with ID: " + cartItemDto.getBookId()));

            OrderItem orderItem = new OrderItem();
            orderItem.setBook(book);
            orderItem.setQuantity(cartItemDto.getQuantity());
            orderItem.setPrice(book.getPrice() * cartItemDto.getQuantity());
            orderItem.setOrder(order);

            total += orderItem.getPrice();
            items.add(orderItem);

            // Remove item from cart
            if (cartItemDto.getId() != null) {
                cartItemRepository.findById(cartItemDto.getId())
                        .ifPresent(cartItemRepository::delete);
            }
        }

        order.setTotalAmount(total);
        order.setOrderItems(items);

        return orderRepository.save(order);
    }

    public List<Order> getUserOrders(Long userId) {
        return orderRepository.findByUserId(userId);
    }
}
