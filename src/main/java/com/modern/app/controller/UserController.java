package com.modern.app.controller;

import com.modern.app.dto.UserRegistrationRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@Slf4j // Provides a logger instance named 'log'
public class UserController {

    /**
     * Displays the user registration form.
     * This maps to a GET request to "/register".
     * It prepares a new UserRegistrationRequest object for the form.
     *
     * @param model The Spring UI model to pass data to the view.
     * @return The name of the Thymeleaf template (e.g., "registrationForm.html").
     */
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("userRegistrationRequest", new UserRegistrationRequest());
        // This assumes a Thymeleaf template named 'registrationForm.html' in src/main/resources/templates
        return "registrationForm";
    }

    /**
     * Handles the submission of the user registration form.
     * This maps to a POST request to "/register".
     *
     * @param request          The DTO containing submitted user data, automatically bound from the form.
     * @param bindingResult    Holds the results of validation and binding errors.
     * @param redirectAttributes Used to add flash attributes for messages after a redirect.
     * @return A redirect URL or the view name for rendering the form again with errors.
     */
    @PostMapping("/register")
    public String registerUser(
            @Valid @ModelAttribute("userRegistrationRequest") UserRegistrationRequest request,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {

        // If there are validation errors (e.g., blank username/email, invalid email format)
        if (bindingResult.hasErrors()) {
            log.warn("Registration form has validation errors.");
            // Return to the registration form to display errors
            return "registrationForm";
        }

        log.info("Processing registration for: {} with email: {}", request.getUsername(), request.getEmail());

        // Simulation of database save based on original legacy logic
        if (request.getUsername().contains("error")) {
            log.warn("Registration failed for user '{}': Username contains 'error'.", request.getUsername());
            // Add a flash attribute to display an error message on the next request after redirect
            redirectAttributes.addFlashAttribute("registrationError", "Username is already registered inside legacy DB.");
            // Redirect back to the registration form
            return "redirect:/register";
        }

        // If registration is successful
        log.info("Account successfully created for user: {}", request.getUsername());
        // Add a flash attribute for a success message
        redirectAttributes.addFlashAttribute("successMessage", "Account successfully created. Please login.");
        // Redirect to a login page or a success confirmation page
        // This assumes a '/login' endpoint exists for showing a login form or success message.
        return "redirect:/login";
    }
}
