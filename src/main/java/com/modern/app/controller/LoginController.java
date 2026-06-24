package com.modern.app.controller;

import com.modern.app.dto.LoginForm;
import jakarta.servlet.http.HttpSession;
import lombok.Data;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

// DTO to represent the login form data
// This replaces com.legacy.app.form.LoginForm
package com.modern.app.dto;

import lombok.Data;

@Data
public class LoginForm {
    private String username;
    private String password;
}

@Controller
@RequestMapping("/login")
public class LoginController {

    // Handles rendering the login page
    @GetMapping
    public String showLoginPage(@ModelAttribute("loginForm") LoginForm loginForm) {
        // "login" refers to a view file, e.g., login.html or login.jsp
        return "login";
    }

    @PostMapping("/process")
    public String processLogin(@ModelAttribute("loginForm") LoginForm loginForm, 
                               HttpSession session, 
                               Model model) {
        
        String username = loginForm.getUsername();
        String password = loginForm.getPassword();

        // Standard hardcoded credentials for demo legacy database check
        if ("admin".equals(username) && "admin123".equals(password)) {
            session.setAttribute("user", username);
            session.setAttribute("role", "ADMIN");
            // "success" refers to a view file, e.g., success.html or success.jsp
            return "redirect:/success"; // Redirect to a success page
        } else if ("user".equals(username) && "user123".equals(password)) {
            session.setAttribute("user", username);
            session.setAttribute("role", "CUSTOMER");
            return "redirect:/success"; // Redirect to a success page
        }

        model.addAttribute("loginError", "Invalid username or password configuration.");
        // Return to the login page to display the error
        return "login"; 
    }

    // A simple success page mapping for demonstration
    @GetMapping("/success")
    public String showSuccessPage(HttpSession session, Model model) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login"; // If not logged in, redirect to login
        }
        model.addAttribute("user", session.getAttribute("user"));
        model.addAttribute("role", session.getAttribute("role"));
        return "success";
    }
}
