package com.modern.app.controller;

import com.modern.app.dto.LoginRequest;
import com.modern.app.service.LoginService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Modernized Spring Boot Controller for handling user login requests.
 * Replaces the legacy Struts LoginAction.
 */
@Controller
@RequestMapping("/login")
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;

    /**
     * Displays the login form.
     * @param model The Spring Model to add attributes for the view.
     * @return The name of the login view template.
     */
    @GetMapping
    public String showLoginForm(Model model) {
        model.addAttribute("loginRequest", new LoginRequest());
        return "login"; // Assumes a 'login.html' Thymeleaf template exists
    }

    /**
     * Processes the login form submission.
     * @param loginRequest DTO containing username and password from the form.
     * @param session The current HTTP session.
     * @param model The Spring Model to add attributes for the view.
     * @return A redirect to the dashboard on success, or back to the login page with an error on failure.
     */
    @PostMapping
    public String login(@ModelAttribute("loginRequest") LoginRequest loginRequest,
                        HttpSession session,
                        Model model) {

        String username = loginRequest.getUsername();
        String password = loginRequest.getPassword();

        // Authenticate using the LoginService, retaining original business logic
        if (loginService.authenticate(username, password)) {
            session.setAttribute("user", username);
            session.setAttribute("role", loginService.getUserRole(username));
            return "redirect:/dashboard"; // Redirect to a success page/endpoint
        } else {
            model.addAttribute("loginError", "Invalid username or password configuration.");
            return "login"; // Go back to the login form with the error message
        }
    }
}

// --- Supporting DTO --- 
// File: src/main/java/com/modern/app/dto/LoginRequest.java
package com.modern.app.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * DTO for capturing login form data.
 * Replaces the legacy Struts LoginForm.
 */
@Getter
@Setter
public class LoginRequest {
    private String username;
    private String password;
}

// --- Supporting Service ---
// File: src/main/java/com/modern/app/service/LoginService.java
package com.modern.app.service;

import org.springframework.stereotype.Service;

/**
 * Service layer for handling login business logic.
 * Encapsulates the authentication mechanism.
 */
@Service
public class LoginService {

    /**
     * Authenticates a user based on provided credentials.
     * @param username The username to authenticate.
     * @param password The password to authenticate.
     * @return true if authentication is successful, false otherwise.
     */
    public boolean authenticate(String username, String password) {
        // Retain original hardcoded credentials for demo purposes
        return ("admin".equals(username) && "admin123".equals(password)) ||
               ("user".equals(username) && "user123".equals(password));
    }

    /**
     * Retrieves the role for a given authenticated username.
     * @param username The authenticated username.
     * @return The user's role (e.g., "ADMIN", "CUSTOMER").
     */
    public String getUserRole(String username) {
        if ("admin".equals(username)) {
            return "ADMIN";
        } else if ("user".equals(username)) {
            return "CUSTOMER";
        }
        return null; // Should ideally not happen if authenticate() passed
    }
}
