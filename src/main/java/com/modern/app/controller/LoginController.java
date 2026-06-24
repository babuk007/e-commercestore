package com.modern.app.controller;

import com.modern.app.dto.LoginRequest;
import com.modern.app.service.AuthService;
import com.modern.app.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/") // Base path for the controller
@RequiredArgsConstructor // Lombok annotation for constructor injection
public class LoginController {

    private final AuthService authService;

    @GetMapping("/login")
    public String showLoginForm(Model model) {
        // Provide a new LoginRequest object for form binding in the view (e.g., Thymeleaf)
        model.addAttribute("loginRequest", new LoginRequest());
        return "login"; // Renders login.html (or login.jsp depending on view resolver config)
    }

    @PostMapping("/login")
    public String processLogin(@ModelAttribute LoginRequest loginRequest,
                               HttpSession session,
                               Model model,
                               RedirectAttributes redirectAttributes) {

        User authenticatedUser = authService.authenticate(loginRequest.getUsername(), loginRequest.getPassword());

        if (authenticatedUser != null) {
            // Authentication successful, set user and role in session
            session.setAttribute("user", authenticatedUser.getUsername());
            session.setAttribute("role", authenticatedUser.getRole());
            // Use RedirectAttributes for a clean Post-Redirect-Get pattern and flash messages
            redirectAttributes.addFlashAttribute("message", "Welcome " + authenticatedUser.getUsername() + "!");
            return "redirect:/dashboard"; // Redirect to a dashboard page
        } else {
            // Authentication failed, add error message to model
            model.addAttribute("loginError", "Invalid username or password configuration.");
            // Add the loginRequest back to the model for pre-filling form fields if desired
            model.addAttribute("loginRequest", loginRequest);
            return "login"; // Return to login page with error message
        }
    }
}

// --- Supporting DTOs and Services (typically in separate files) ---

// src/main/java/com/modern/app/dto/LoginRequest.java
/*
package com.modern.app.dto;

import lombok.Data;

@Data // Lombok annotation for getters, setters, equals, hashCode, toString
public class LoginRequest {
    private String username;
    private String password;
}
*/

// src/main/java/com/modern/app/model/User.java
/*
package com.modern.app.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor // Lombok annotation for an all-args constructor
public class User {
    private String username;
    private String role;
}
*/

// src/main/java/com/modern/app/service/AuthService.java
/*
package com.modern.app.service;

import com.modern.app.model.User;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    public User authenticate(String username, String password) {
        // Mimic legacy hardcoded credentials. In a real app, this would use a database, LDAP, etc.
        if ("admin".equals(username) && "admin123".equals(password)) {
            return new User(username, "ADMIN");
        } else if ("user".equals(username) && "user123".equals(password)) {
            return new User(username, "CUSTOMER");
        }
        return null; // Authentication failed
    }
}
*/