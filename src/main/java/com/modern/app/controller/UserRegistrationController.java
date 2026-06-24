package com.modern.app.controller;

import com.modern.app.dto.UserRegistrationRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Modernized Spring Boot Controller replacing the legacy Struts UserAction.
 * Handles user registration form submissions.
 */
@Controller
@RequestMapping("/register") // Base path for registration operations
public class UserRegistrationController {

    /**
     * Handles POST requests for user registration.
     * Replaces the execute method of the Struts Action.
     *
     * @param userRequest The DTO populated with form data (equivalent to Struts ActionForm).
     * @param model The Spring Model to pass attributes to the view (replaces HttpServletRequest.setAttribute).
     * @return The logical view name to render (replaces Struts ActionForward).
     */
    @PostMapping
    public String registerUser(@ModelAttribute UserRegistrationRequest userRequest, Model model) {
        String username = userRequest.getUsername();
        String email = userRequest.getEmail();

        System.out.println("Processing registration for: " + username + " with email: " + email);

        // Simulation of database save, retaining original business logic
        if (username != null && username.contains("error")) {
            model.addAttribute("registrationError", "Username is already registered inside legacy DB.");
            // Returns a view name, e.g., 'registration-failure.html'
            return "registration-failure"; 
        }

        model.addAttribute("successMessage", "Account successfully created. Please login.");
        // Returns a view name, e.g., 'registration-success.html'
        return "registration-success";
    }
}

// --- Supporting DTO for form data (would be in src/main/java/com/modern/app/dto/UserRegistrationRequest.java) ---
package com.modern.app.dto;

/**
 * Data Transfer Object (DTO) for user registration requests.
 * Replaces the legacy Struts UserForm.
 */
public class UserRegistrationRequest {
    private String username;
    private String email;

    public UserRegistrationRequest() {
    }

    public UserRegistrationRequest(String username, String email) {
        this.username = username;
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "UserRegistrationRequest{" +
               "username='" + username + '\'' +
               ", email='" + email + '\'' +
               '}';
    }
}
