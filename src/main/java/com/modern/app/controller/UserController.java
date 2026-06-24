package com.modern.app.controller;

import com.modern.app.dto.UserRegistrationDto;
import com.modern.app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // Handles GET requests to display the registration form
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("userRegistrationDto", new UserRegistrationDto());
        return "registration-form"; // Assumes a Thymeleaf/JSP template named 'registration-form.html' or similar
    }

    // Handles POST requests for user registration
    @PostMapping("/register")
    public String registerUser(@ModelAttribute UserRegistrationDto userDto,
                               RedirectAttributes redirectAttributes,
                               Model model) {

        System.out.println("Processing registration for: " + userDto.getUsername() + " with email: " + userDto.getEmail());

        // Delegate business logic to the UserService
        if (!userService.processRegistration(userDto.getUsername(), userDto.getEmail())) {
            // If registration fails (e.g., username contains "error" as per legacy logic)
            model.addAttribute("registrationError", "Username is already registered inside legacy DB.");
            return "registration-form"; // Return to the registration form, displaying the error
        }

        // If registration is successful, add a flash attribute and redirect to a success page
        redirectAttributes.addFlashAttribute("successMessage", "Account successfully created. Please login.");
        return "redirect:/register-success";
    }

    // Handles GET requests for the registration success page
    @GetMapping("/register-success")
    public String registrationSuccess() {
        return "registration-success"; // Assumes a Thymeleaf/JSP template named 'registration-success.html'
    }
}
