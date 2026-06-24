package com.modern.app.controller;

import com.modern.app.dto.LoginForm;
import com.modern.app.service.LoginService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;


// --- DTO and Service Layer (Co-located for single file output; normally separate files) ---

// Represents the data for the login form, replacing the Struts 'loginForm' form-bean.
// Uses a Java 17 record for immutability and conciseness.
// jakarta.validation annotations replace Struts validation definitions.
record LoginForm(
    @jakarta.validation.constraints.NotBlank(message = "Username cannot be empty")
    String username,
    @jakarta.validation.constraints.NotBlank(message = "Password cannot be empty")
    String password
) {}

// Interface for the login service, representing business logic.
// In a real application, this would have more complex interactions (e.g., database, security context).
interface LoginService {
    boolean authenticate(String username, String password);
}

// Simple implementation of the LoginService, marked as a Spring service component.
@org.springframework.stereotype.Service
class LoginServiceImpl implements LoginService {
    @Override
    public boolean authenticate(String username, String password) {
        // Placeholder for actual authentication logic.
        // In a real app, this would integrate with Spring Security, a UserDetailsService, etc.
        return "user".equals(username) && "pass".equals(password); // Simple hardcoded check
    }
}


// --- Spring MVC Controller (Replaces the Struts LoginAction) ---

// @Controller indicates this class is a Spring MVC controller that handles web requests.
@Controller
// @RequestMapping("/") can be used for a base path, or methods can define full paths.
@RequestMapping("/")
// @RequiredArgsConstructor from Lombok generates a constructor for final fields,
// enabling clean constructor injection of dependencies (e.g., LoginService).
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;

    // Handles GET requests to "/login", serving the login page.
    // Corresponds to the 'input="/pages/login.jsp"' path in Struts.
    @GetMapping("/login")
    public String showLoginPage(Model model) {
        // Add an empty LoginForm object to the model for form binding in the view.
        // The view (e.g., login.jsp or login.html) will use this to render the form.
        model.addAttribute("loginForm", new LoginForm("", ""));
        // Returns the logical view name "login". Spring's ViewResolver will map this
        // to an actual view file (e.g., /WEB-INF/jsp/login.jsp or /templates/login.html).
        return "login"; 
    }

    // Handles POST requests to "/login", processing the login form submission.
    // Corresponds to the '<action path="/login" ... validate="true">' in Struts.
    @PostMapping("/login")
    public String processLogin(
            @Valid @ModelAttribute("loginForm") LoginForm loginForm, // Binds form data to LoginForm and applies validation.
            BindingResult bindingResult, // Holds validation errors.
            Model model // Used to add attributes to the view.
    ) {

        // Check for validation errors. If present, return to the login page.
        // Corresponds to '<forward name="failure" path="/pages/login.jsp"/>' for validation failures.
        if (bindingResult.hasErrors()) {
            return "login"; // Return to the login view to display errors.
        }

        // Authenticate the user using the injected LoginService.
        // This encapsulates the business logic that was typically in the Struts Action's execute() method.
        if (loginService.authenticate(loginForm.username(), loginForm.password())) {
            // On successful authentication, redirect to the products page.
            // Corresponds to '<forward name="success" path="/pages/products.jsp"/>'.
            // 'redirect:/products' performs a client-side redirect, resulting in a new GET request.
            return "redirect:/products"; 
        } else {
            // On authentication failure, add an error message to the model and return to the login page.
            // Corresponds to '<forward name="failure" path="/pages/login.jsp"/>' for authentication failures.
            model.addAttribute("loginError", "Invalid username or password.");
            return "login"; 
        }
    }

    // --- Handling Global Forwards and Other Actions (Illustrative) ---

    // Handles GET requests to the root path, simulating the 'welcome' global forward.
    // Corresponds to '<forward name="welcome" path="/index.jsp"/>'.
    @GetMapping("/")
    public String showWelcomePage() {
        return "index"; // Maps to /index.jsp
    }

    // Handles GET requests to a simulated error page.
    // Corresponds to '<forward name="error" path="/pages/error.jsp"/>'.
    // For robust error handling, Spring's @ControllerAdvice is generally preferred.
    @GetMapping("/error-page") 
    public String showErrorPage() {
        return "error"; // Maps to /pages/error.jsp
    }

    // A placeholder for the products page, which the LoginController redirects to.
    // In a real modernized application, this would be part of a dedicated ProductController.
    // Corresponds to '/pages/products.jsp' view.
    @GetMapping("/products")
    public String showProductsPage() {
        // Logic to fetch and display products would go here, typically calling a ProductService.
        return "products"; 
    }

    // Other legacy actions (e.g., /register, /cart, /checkout) would be similarly
    // translated into their own dedicated Spring Controllers (e.g., UserController,
    // CartController, CheckoutController) with their respective DTOs and Services.
}
