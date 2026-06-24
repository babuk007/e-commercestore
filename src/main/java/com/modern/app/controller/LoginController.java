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
@RequestMapping("/")
public class LoginController {

    // In a real application, authentication logic would be delegated to a dedicated service (e.g., UserService)
    // and ideally integrated with Spring Security for robust authentication and authorization.

    /**
     * Handles GET requests to display the login page.
     * Provides an empty LoginForm object for the HTML form to bind to.
     * @param model The Spring Model to add attributes for the view.
     * @return The logical view name "login" (e.g., maps to login.html or login.jsp).
     */
    @GetMapping("/login")
    public String showLoginPage(Model model) {
        model.addAttribute("loginForm", new LoginForm());
        return "login"; 
    }

    /**
     * Handles POST requests for login form submission.
     * Authenticates the user based on hardcoded credentials (simulating a legacy check).
     * On success, sets session attributes and redirects to the dashboard.
     * On failure, adds an error message to the model and returns to the login page.
     * 
     * @param loginForm The LoginForm object populated with submitted username and password.
     * @param session The current HTTP session.
     * @param model The Spring Model to add attributes for the view.
     * @return A redirect string to the dashboard on success, or the login view name on failure.
     */
    @PostMapping("/login")
    public String processLogin(@ModelAttribute("loginForm") LoginForm loginForm,
                               HttpSession session,
                               Model model) {

        String username = loginForm.getUsername();
        String password = loginForm.getPassword();

        // --- Legacy Authentication Logic (Modernize to a Service/Spring Security in production) ---
        if (("admin".equals(username) && "admin123".equals(password)) ||
            ("user".equals(username) && "user123".equals(password))) {
            
            // Set user and role in session upon successful authentication, mirroring legacy behavior
            session.setAttribute("user", username);
            session.setAttribute("role", "admin".equals(username) ? "ADMIN" : "CUSTOMER");
            
            // Redirect to a dashboard or home page after successful login (POST-Redirect-GET pattern)
            return "redirect:/dashboard";
        } else {
            // Add error message to the model if authentication fails
            model.addAttribute("loginError", "Invalid username or password configuration.");
            // Return to the login page, allowing the error message to be displayed
            return "login";
        }
    }

    /**
     * Handles GET requests for user logout.
     * Invalidates the current session.
     * @param session The current HTTP session.
     * @return A redirect string to the login page.
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Invalidate the current session to log out the user
        return "redirect:/login?logout"; // Redirect to login page with an optional parameter
    }

    /**
     * Handles GET requests for a simple dashboard page.
     * Basic check if user is logged in via session attribute.
     * @param model The Spring Model to add attributes for the view.
     * @param session The current HTTP session.
     * @return The logical view name "dashboard" or a redirect to login if not authenticated.
     */
    @GetMapping("/dashboard")
    public String showDashboard(Model model, HttpSession session) {
        // Basic check for authenticated user. In a real application, this would be handled by Spring Security.
        if (session.getAttribute("user") == null) {
            return "redirect:/login"; // Not logged in, redirect to login
        }
        // Add user details to the model for display on the dashboard page
        model.addAttribute("currentUser", session.getAttribute("user"));
        model.addAttribute("currentRole", session.getAttribute("role"));
        return "dashboard"; // Renders 'dashboard.html' or 'dashboard.jsp'
    }
}