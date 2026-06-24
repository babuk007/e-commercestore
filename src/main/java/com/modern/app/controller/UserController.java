package com.modern.app.controller;

import com.modern.app.dto.UserRegistrationRequest;
import com.modern.app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("userRegistrationRequest", new UserRegistrationRequest());
        return "registration-form"; // Assuming a Thymeleaf template named registration-form.html
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute("userRegistrationRequest") UserRegistrationRequest userRequest, Model model) {
        if (userService.registerUser(userRequest)) {
            model.addAttribute("successMessage", "Account successfully created. Please login.");
            return "registration-success"; // Maps to a success view
        } else {
            model.addAttribute("registrationError", "Username is already registered inside legacy DB.");
            return "registration-failure"; // Maps to a failure view
        }
    }
}
