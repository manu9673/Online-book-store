package com.bookstore.repository;

import com.bookstore.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    
    
    User findByEmailAndPassword(String email, String password);

    Optional<User> findByFullName(String fullName);
    Optional<User> findByEmail(String email);


    boolean existsByEmail(String email); // Optional but useful

}
