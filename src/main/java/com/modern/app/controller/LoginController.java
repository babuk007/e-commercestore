package com.modern.app.controller;

import com.modern.app.form.LoginForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/login")
public class LoginController {

    // Displays the login form
    @GetMapping
    public String showLoginForm(Model model) {
        model.addAttribute("loginForm", new LoginForm());
        return "login"; // Assumes a 'login.html' (or .jsp) template
    }

    // Handles login form submission
    @PostMapping
    public String processLogin(@ModelAttribute("loginForm") LoginForm loginForm, HttpSession session, Model model) {
        String username = loginForm.getUsername();
        String password = loginForm.getPassword();

        // Modernized equivalent of legacy hardcoded credentials
        if ("admin".equals(username) && "admin123".equals(password)) {
            session.setAttribute("user", username);
            session.setAttribute("role", "ADMIN");
            return "redirect:/dashboard"; // Redirect to a success page/dashboard
        } else if ("user".equals(username) && "user123".equals(password)) {
            session.setAttribute("user", username);
            session.setAttribute("role", "CUSTOMER");
            return "redirect:/dashboard"; // Redirect to a success page/dashboard
        }

        // If authentication fails
        model.addAttribute("loginError", "Invalid username or password configuration.");
        return "login"; // Stay on the login page with an error message
    }
}

// --- Supporting POJO for the Login Form (would typically be in com.modern.app.form.LoginForm.java) ---
package com.modern.app.form;

public class LoginForm {
    private String username;
    private String password;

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