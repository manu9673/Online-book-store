package com.bookstore.repository;

import com.bookstore.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUserId(Long userId); // make sure this method exists
    @Query("SELECT c FROM CartItem c WHERE c.user.id = :userId")
    List<CartItem> getCartItemsForUser(@Param("userId") Long userId);

}
