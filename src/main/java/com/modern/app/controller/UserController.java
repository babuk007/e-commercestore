package com.modern.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Represents the form data for user registration.
 * This modernizes the Struts ActionForm, replacing it with a simple Java record.
 * In a larger application, this would typically reside in a 'dto' package (e.g., com.modern.app.dto.UserForm).
 * For the purpose of this single-file output, it is defined here alongside the controller.
 */
public record UserForm(String username, String email) {}

/**
 * Modernized Spring Boot controller for user registration, replacing the legacy Struts UserAction.
 *
 * This class handles POST requests to "/users/register", processing user registration.
 * It translates Struts Action concepts to Spring MVC:
 * - Struts Action -> Spring @Controller
 * - ActionForm -> UserForm record (bound automatically by Spring)
 * - execute method -> @PostMapping("/register") method
 * - ActionForward -> "redirect:" with RedirectAttributes for flash messages (Post-Redirect-Get pattern)
 */
@Controller
@RequestMapping("/users")
public class UserController {

    /**
     * Handles the user registration POST request.
     * This method directly replaces the logic found in the legacy Struts UserAction's execute method.
     *
     * @param userForm The form data submitted by the user, automatically bound by Spring.
     * @param redirectAttributes Used to add flash attributes for passing messages across redirects.
     * @return A String representing the redirect path after processing the registration.
     */
    @PostMapping("/register")
    public String registerUser(UserForm userForm, RedirectAttributes redirectAttributes) {

        String username = userForm.username();
        String email = userForm.email();

        // Retains the original logging/debugging statement
        System.out.println("Processing registration for: " + (username != null ? username : "N/A") + " with email: " + (email != null ? email : "N/A"));

        // Retains the original business logic: simulate database save and check for "error" in username.
        // This logic maps directly from the legacy Struts Action's conditional forwarding.
        if (username != null && username.contains("error")) {
            // Simulates mapping.findForward("failure") by adding an error message
            // as a flash attribute and redirecting back to the registration form.
            redirectAttributes.addFlashAttribute("registrationError", "Username is already registered inside legacy DB.");
            return "redirect:/users/register"; // Assumes /users/register (GET) displays the form
        }

        // Simulates mapping.findForward("success") by adding a success message
        // as a flash attribute and redirecting to a login page.
        redirectAttributes.addFlashAttribute("successMessage", "Account successfully created. Please login.");
        return "redirect:/login"; // Assumes a login page exists at /login
    }
}
