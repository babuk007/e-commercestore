package com.modern.app.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Collections; // For example product/cart/order lists

/**
 * This controller centralizes all action mappings from the legacy struts-config.xml.
 * In a real-world Spring Boot application, these would typically be split into
 * multiple, smaller, focused controller classes (e.g., LoginController, ProductController, etc.)
 * for better organization and maintainability.
 * DTOs are defined as static nested classes for the purpose of demonstrating a single modernized file.
 * They would ideally be in their own package (e.g., `com.modern.app.form`).
 */
@Controller
public class MainApplicationController {

    // --- Legacy ActionForm Beans Definitions (as nested DTOs) ---

    @Data
    public static class LoginForm {
        @NotBlank(message = "Username cannot be empty")
        private String username;
        @NotBlank(message = "Password cannot be empty")
        private String password;
    }

    @Data
    public static class UserForm {
        @NotBlank(message = "Username cannot be empty")
        private String username;
        @NotBlank(message = "Email cannot be empty")
        @Email(message = "Invalid email format")
        private String email;
        @NotBlank(message = "Password cannot be empty")
        private String password;
    }

    @Data
    public static class ProductForm {
        // Example fields, not strictly used in current mappings but kept for completeness
        private String productId;
        private String productName;
    }

    @Data
    public static class CartForm {
        // Example fields for updating cart
        private String itemId;
        private int quantity;
    }

    @Data
    public static class FeedbackForm {
        @NotBlank(message = "Name cannot be empty")
        private String name;
        @NotBlank(message = "Email cannot be empty")
        @Email(message = "Invalid email format")
        private String email;
        @NotBlank(message = "Message cannot be empty")
        private String message;
    }

    // --- Global Forwards ---

    /**
     * Maps the '/' path to the 'index.jsp' (or 'index.html'/'index.jsp' if configured).
     * Corresponds to the global forward 'welcome' path="/index.jsp".
     */
    @GetMapping("/")
    public String welcome() {
        return "index"; // Assumes a ViewResolver maps "index" to "/index.jsp"
    }

    /**
     * Spring Boot provides a default error handling mechanism (e.g., BasicErrorController).
     * To explicitly map to '/pages/error.jsp' as per Struts global forward 'error', a custom
     * ErrorController or configuration could be used. For simplicity, we assume Spring Boot's
     * default or a simple mapping if an error state is explicitly forwarded.
     */
    // @GetMapping("/error")
    // public String errorPage() {
    //     return "pages/error"; // Assumes a ViewResolver maps "pages/error" to "/pages/error.jsp"
    // }

    // --- Action Mappings ---

    // 1. Login Action
    /**
     * Displays the login form. Corresponds to Struts action input="/pages/login.jsp".
     */
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("loginForm", new LoginForm());
        return "pages/login"; // Assumes ViewResolver maps "pages/login" to "/pages/login.jsp"
    }

    /**
     * Processes login submission. Corresponds to com.legacy.app.action.LoginAction.
     */
    @PostMapping("/login")
    public String processLogin(@Valid @ModelAttribute("loginForm") LoginForm loginForm,
                               BindingResult result,
                               RedirectAttributes redirectAttributes,
                               Model model) {
        if (result.hasErrors()) {
            // If validation fails, return to the login page with errors (Struts input/failure path)
            return "pages/login";
        }
        // Simulate login logic
        if ("user".equals(loginForm.getUsername()) && "password".equals(loginForm.getPassword())) {
            redirectAttributes.addFlashAttribute("message", "Login successful!");
            return "redirect:/products"; // Corresponds to Struts forward name="success" path="/pages/products.jsp"
        } else {
            model.addAttribute("errorMessage", "Invalid username or password.");
            return "pages/login"; // Corresponds to Struts forward name="failure" path="/pages/login.jsp"
        }
    }

    // 2. User Registration/Profile Action
    /**
     * Displays the user registration form. Corresponds to Struts action input="/pages/register.jsp".
     */
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("userForm", new UserForm());
        return "pages/register"; // Assumes ViewResolver maps "pages/register" to "/pages/register.jsp"
    }

    /**
     * Processes user registration. Corresponds to com.legacy.app.action.UserAction.
     */
    @PostMapping("/register")
    public String processRegistration(@Valid @ModelAttribute("userForm") UserForm userForm,
                                      BindingResult result,
                                      RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "pages/register"; // Corresponds to Struts forward name="failure" path="/pages/register.jsp"
        }
        // Simulate registration logic (e.g., save userForm data)
        redirectAttributes.addFlashAttribute("message", "Registration successful! Please log in.");
        return "redirect:/login"; // Corresponds to Struts forward name="success" path="/pages/login.jsp"
    }

    // 3. Product Browsing Action
    /**
     * Lists all products. Corresponds to Struts forward name="list" path="/pages/products.jsp".
     */
    @GetMapping("/products")
    public String listProducts(Model model) {
        // Simulate fetching products from a service
        model.addAttribute("products", Collections.emptyList()); // Placeholder list
        return "pages/products"; // Assumes ViewResolver maps "pages/products" to "/pages/products.jsp"
    }

    /**
     * Displays details for a single product. Corresponds to Struts forward name="detail" path="/pages/product_detail.jsp".
     */
    @GetMapping("/products/{id}")
    public String productDetail(@PathVariable("id") String productId, Model model) {
        // Simulate fetching product detail by ID
        model.addAttribute("product", "Product Detail for " + productId); // Placeholder data
        return "pages/product_detail"; // Assumes ViewResolver maps to "/pages/product_detail.jsp"
    }

    // 4. Shopping Cart Management Action
    /**
     * Displays the shopping cart contents. Corresponds to Struts forward name="view" path="/pages/cart.jsp".
     */
    @GetMapping("/cart")
    public String viewCart(Model model) {
        // Simulate fetching cart items
        model.addAttribute("cartItems", Collections.emptyList()); // Placeholder list
        return "pages/cart"; // Assumes ViewResolver maps to "/pages/cart.jsp"
    }

    /**
     * Processes cart updates (e.g., add item, change quantity). Corresponds to Struts 'update' forward
     * which redirects to 'cart.do?method=view'. In Spring, this is a redirect to the cart view URL.
     * Assumes a POST request for updates for better RESTful practice.
     */
    @PostMapping("/cart/update") 
    public String updateCart(@ModelAttribute("cartForm") CartForm cartForm, RedirectAttributes redirectAttributes) {
        // Simulate cart update logic using cartForm data
        redirectAttributes.addFlashAttribute("message", "Cart updated successfully!");
        return "redirect:/cart"; // Corresponds to Struts 'update' forward redirect
    }

    // 5. Checkout Processing Action
    /**
     * Displays the checkout form. Corresponds to Struts forward name="form" path="/pages/checkout.jsp".
     */
    @GetMapping("/checkout")
    public String showCheckoutForm() {
        return "pages/checkout"; // Assumes ViewResolver maps to "/pages/checkout.jsp"
    }

    /**
     * Processes the checkout submission. Corresponds to com.legacy.app.action.CheckoutAction.
     */
    @PostMapping("/checkout")
    public String processCheckout(RedirectAttributes redirectAttributes) {
        // Simulate checkout logic
        boolean checkoutSuccess = true; // Placeholder for actual business logic result
        if (checkoutSuccess) {
            redirectAttributes.addFlashAttribute("message", "Order placed successfully!");
            return "redirect:/orders"; // Corresponds to Struts forward name="success" path="/pages/orders.jsp"
        } else {
            return "pages/checkout"; // Corresponds to Struts forward name="failure" path="/pages/checkout.jsp"
        }
    }

    // 6. Order History Display Action
    /**
     * Displays the user's order history. Corresponds to com.legacy.app.action.OrderHistoryAction.
     */
    @GetMapping("/orders")
    public String viewOrders(Model model) {
        // Simulate fetching order history
        model.addAttribute("orders", Collections.emptyList()); // Placeholder list
        return "pages/orders"; // Corresponds to Struts forward name="success" path="/pages/orders.jsp"
    }

    // 7. Administration Dashboard Action
    /**
     * Displays the administration dashboard. Corresponds to com.legacy.app.action.AdminDashboardAction.
     */
    @GetMapping("/admin")
    public String adminDashboard(Model model) {
        // Simulate fetching admin dashboard data
        model.addAttribute("dashboardStats", "Admin data summary"); // Placeholder data
        return "pages/admin"; // Corresponds to Struts forward name="dashboard" path="/pages/admin.jsp"
    }

    /**
     * Handles unauthorized access for admin features by redirecting to login. This typically
     * would be managed by Spring Security, but an explicit redirect is provided for direct mapping.
     * Corresponds to Struts forward name="unauthorized" path="/pages/login.jsp".
     */
    @GetMapping("/admin/unauthorized")
    public String adminUnauthorized(RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("errorMessage", "Access denied. Please log in.");
        return "redirect:/login"; // Redirects to login page
    }

    // 8. Feedback/Contact Submission Action
    /**
     * Displays the feedback submission form. Corresponds to Struts action input="/pages/feedback.jsp".
     */
    @GetMapping("/feedback")
    public String showFeedbackForm(Model model) {
        model.addAttribute("feedbackForm", new FeedbackForm());
        return "pages/feedback"; // Assumes ViewResolver maps to "/pages/feedback.jsp"
    }

    /**
     * Processes feedback submission. Corresponds to com.legacy.app.action.FeedbackAction.
     */
    @PostMapping("/feedback")
    public String submitFeedback(@Valid @ModelAttribute("feedbackForm") FeedbackForm feedbackForm,
                                     BindingResult result,
                                     RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "pages/feedback"; // Corresponds to Struts forward name="failure" path="/pages/feedback.jsp"
        }
        // Simulate feedback submission logic
        redirectAttributes.addFlashAttribute("message", "Thank you for your feedback!");
        return "pages/feedback_success"; // Corresponds to Struts forward name="success" path="/pages/feedback_success.jsp"
    }
}