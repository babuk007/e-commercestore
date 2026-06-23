package com.modern.app.controller;

import com.modern.app.dto.LoginRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
public class LoginController {

    // Handles GET requests to display the login form
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("loginRequest", new LoginRequest()); // For data binding in the form
        return "login"; // This will resolve to a view named 'login' (e.g., login.html in Thymeleaf)
    }

    // Handles POST requests for login submission
    @PostMapping("/login")
    public String processLogin(@ModelAttribute("loginRequest") LoginRequest loginRequest, HttpSession session, Model model) {
        String username = loginRequest.getUsername();
        String password = loginRequest.getPassword();

        // Standard hardcoded credentials for demo (should be replaced by a proper AuthService)
        if ("admin".equals(username) && "admin123".equals(password)) {
            session.setAttribute("user", username);
            session.setAttribute("role", "ADMIN");
            return "redirect:/home"; // Redirect to a success page or dashboard
        } else if ("user".equals(username) && "user123".equals(password)) {
            session.setAttribute("user", username);
            session.setAttribute("role", "CUSTOMER");
            return "redirect:/home"; // Redirect to a success page or dashboard
        }

        model.addAttribute("loginError", "Invalid username or password configuration.");
        return "login"; // Return to the login page with an error message
    }
}

// A simple DTO (Data Transfer Object) for login request, typically in src/main/java/com/modern/app/dto/LoginRequest.java
// package com.modern.app.dto;
// public class LoginRequest {
//     private String username;
//     private String password;
//
//     public String getUsername() { return username; }
//     public void setUsername(String username) { this.username = username; }
//     public String getPassword() { return password; }
//     public void setPassword(String password) { this.password = password; }
// }