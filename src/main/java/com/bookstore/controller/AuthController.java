package com.bookstore.controller;
                                                                                                                                               
import com.bookstore.dto.UserDto;
import com.bookstore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@Controller
public class AuthController {

    private final UserService userService;

    @Autowired
    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // Show login page
    @GetMapping("/login")
    public String loginPage() {
        return "login";  // templates/login.html
    }

    // Show register form
    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("user", new UserDto());
        return "register";  // templates/register.html
    }

    // Handle form submission (POST request)
    @PostMapping("/register")
    public String processRegistration(
            @ModelAttribute("user") @Valid UserDto userDto,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            return "register";  // Return with validation errors
        }

        if (userService.emailExists(userDto.getEmail())) {
            model.addAttribute("emailError", "Email already registered");
            return "register";
        }

        userService.registerUser(userDto);
        return "redirect:/login?success";  // Redirect to login with success message
    }

    // Home page
    @GetMapping("/")
    public String homePage() {
        return "home";  // templates/home.html
    }
}