package com.modern.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

// Assuming com.legacy.app.action.LoginAction
// This class now handles login requests in a Spring Boot application.
@Controller
@RequestMapping("/login")
public class LoginController {

    private final LoginService loginService;

    // Using constructor injection for dependencies
    @Autowired // @RequiredArgsConstructor could also be used if Lombok is present
    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    // Handles GET requests to display the login form
    // Corresponds to 'input="/pages/login.jsp"' for initial form display
    @GetMapping
    public String showLoginForm(Model model) {
        // Add an empty LoginForm object to the model for form binding
        model.addAttribute("loginForm", new LoginForm());
        // Returns the name of the Thymeleaf (or JSP) template located at src/main/resources/templates/login.html
        return "login"; // Maps to /pages/login.jsp in the legacy app
    }

    // Handles POST requests for login form submission
    // Corresponds to the '/login' action with 'name="loginForm"' and 'validate="true"'
    @PostMapping
    public String processLogin(@Valid @ModelAttribute("loginForm") LoginForm loginForm, BindingResult bindingResult, Model model) {

        // Check for validation errors, similar to Struts 'validate="true"'
        if (bindingResult.hasErrors()) {
            // If validation fails, return to the login page (input page)
            // Corresponds to '<forward name="failure" path="/pages/login.jsp"/>'
            return "login";
        }

        // Authenticate user using the service layer
        if (loginService.authenticate(loginForm.getUsername(), loginForm.getPassword())) {
            // If authentication is successful, redirect to the products page
            // Corresponds to '<forward name="success" path="/pages/products.jsp"/>'
            // Using redirect prevents double submission and makes the browser URL reflect the new page
            return "redirect:/products";
        } else {
            // If authentication fails, add an error message and return to the login page
            model.addAttribute("error", "Invalid username or password.");
            // Corresponds to '<forward name="failure" path="/pages/login.jsp"/>'
            return "login";
        }
    }

    /**
     * LoginForm DTO (Data Transfer Object)
     * Represents the data submitted from the login form.
     * This replaces 'com.legacy.app.form.LoginForm' from the Struts configuration.
     * In a real application, this would be in 'com.modern.app.dto' package.
     */
    public static class LoginForm {
        @NotBlank(message = "Username cannot be empty")
        private String username;

        @NotBlank(message = "Password cannot be empty")
        private String password;

        // Getters and Setters
        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }

    /**
     * LoginService Interface and Implementation
     * This component handles the business logic for user authentication.
     * This replaces the business logic that would typically be within or called by 'com.legacy.app.action.LoginAction'.
     * In a real application, this would be in 'com.modern.app.service' package.
     */
    public interface LoginService {
        boolean authenticate(String username, String password);
    }

    @Service
    public static class LoginServiceImpl implements LoginService {
        @Override
        public boolean authenticate(String username, String password) {
            // Simulate authentication logic (e.g., checking against a database)
            return "user".equals(username) && "password".equals(password);
        }
    }
}
