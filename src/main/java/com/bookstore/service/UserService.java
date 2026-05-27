package com.bookstore.service;

import com.bookstore.dto.UserDto;
import com.bookstore.entity.User;
import com.bookstore.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void registerUser(UserDto userDto) {

        User user = new User();
        user.setFullName(userDto.getName());
        user.setEmail(userDto.getEmail());

        // Encode password properly
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));

        // Default role
        user.setRole("USER");

        userRepository.save(user);
    }

    public boolean emailExists(String email) {
        return userRepository.findByEmail(email).isPresent();
    }
}