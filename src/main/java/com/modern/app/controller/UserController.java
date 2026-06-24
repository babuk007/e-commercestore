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
@RequiredArgsConstructor // For constructor injection of UserService via Lombok
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    private final UserService userService; // Injected via constructor

    /**
     * Displays the user registration form.
     * Handles GET requests to /users/register.
     *
     * @param model The Spring Model to add attributes for the view.
     * @return The logical view name for the registration form (e.g., 'registration-form.html').
     */
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        // Add an empty UserRegistrationRequest to the model for form binding
        model.addAttribute("userRegistrationRequest", new UserRegistrationRequest());
        return "registration-form"; // Assumes a Thymeleaf or JSP template named 'registration-form'
    }

    /**
     * Handles the submission of the user registration form.
     * Processes POST requests to /users/register. This method translates the core business logic
     * found in the legacy Struts Action's execute method.
     *
     * @param request The DTO holding user registration data submitted from the form.
     * @param model   The Spring Model to add attributes for the view (e.g., success/error messages).
     * @return The logical view name for success or failure, based on the registration outcome.
     */
    @PostMapping("/register")
    public String registerUser(@ModelAttribute("userRegistrationRequest") UserRegistrationRequest request,
                               Model model) {
        
        log.info("Received registration request for: {} with email: {}", request.getUsername(), request.getEmail());

        // Delegate the business logic to the UserService
        if (userService.registerUser(request)) {
            // If registration is successful, add a success message to the model
            model.addAttribute("successMessage", "Account successfully created. Please login.");
            return "registration-success"; // Return view name for successful registration
        } else {
            // If registration fails (simulated by 'error' in username),
            // add an error message to the model
            model.addAttribute("registrationError", "Username is already registered inside legacy DB.");
            return "registration-failure"; // Return view name for failed registration
        }
    }
}
