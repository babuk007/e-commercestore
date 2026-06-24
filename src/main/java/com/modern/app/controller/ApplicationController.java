package com.modern.app.controller;

import com.modern.app.dto.CartRequest;
import com.modern.app.dto.FeedbackRequest;
import com.modern.app.dto.LoginRequest;
import com.modern.app.dto.ProductRequest;
import com.modern.app.dto.UserRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * This controller centralizes the logic for various application actions,
 * translating the legacy Struts 'action-mappings' from struts-config.xml.
 * In a real-world, larger Spring Boot application, these methods would ideally
 * be distributed across multiple, more specialized controller classes (e.g.,
 * LoginController, ProductController, etc.) for better separation of concerns.
 */
@Controller
public class ApplicationController {

    // Home/Welcome Page - corresponds to global-forward 'welcome'
    @GetMapping("/")
    public String welcomePage() {
        return "index"; // Assumes index.html in src/main/resources/templates/
    }

    // 1. Login Action
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("loginRequest", new LoginRequest());
        return "pages/login"; // Corresponds to input="/pages/login.jsp"
    }

    @PostMapping("/login")
    public String processLogin(@Valid @ModelAttribute("loginRequest") LoginRequest loginRequest, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "pages/login"; // Forward 'failure' or input page on validation error
        }
        // Simulate login logic
        if ("user".equals(loginRequest.getUsername()) && "password".equals(loginRequest.getPassword())) {
            model.addAttribute("message", "Login successful!");
            return "redirect:/products"; // Forward 'success' path="/pages/products.jsp"
        } else {
            model.addAttribute("errorMessage", "Invalid credentials");
            return "pages/login"; // Forward 'failure' path="/pages/login.jsp"
        }
    }

    // 2. User Registration/Profile Action
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("userRequest", new UserRequest());
        return "pages/register"; // Corresponds to input="/pages/register.jsp"
    }

    @PostMapping("/register")
    public String processRegistration(@Valid @ModelAttribute("userRequest") UserRequest userRequest, BindingResult bindingResult, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "pages/register"; // Forward 'failure' on validation error
        }
        // Simulate user registration logic
        System.out.println("Registering user: " + userRequest.getUsername());
        redirectAttributes.addFlashAttribute("successMessage", "Registration successful! Please login.");
        return "redirect:/login"; // Forward 'success' path="/pages/login.jsp"
    }

    // 3. Product Browsing Action
    @GetMapping("/products")
    public String listProducts(Model model) {
        // Simulate fetching product list
        model.addAttribute("products", "[Product 1, Product 2, Product 3]");
        return "pages/products"; // Forward 'list' path="/pages/products.jsp"
    }

    @GetMapping("/products/{id}")
    public String viewProductDetail(@PathVariable Long id, Model model) {
        // Simulate fetching product detail by ID
        model.addAttribute("productId", id);
        model.addAttribute("productDetail", "Details for product " + id);
        return "pages/product_detail"; // Forward 'detail' path="/pages/product_detail.jsp"
    }

    // 4. Shopping Cart Management Action
    @GetMapping("/cart")
    public String viewCart(Model model) {
        // Simulate fetching cart contents
        model.addAttribute("cartItems", "[Item A, Item B]");
        return "pages/cart"; // Forward 'view' path="/pages/cart.jsp"
    }

    @PostMapping("/cart/update")
    public String updateCart(@ModelAttribute("cartRequest") CartRequest cartRequest, RedirectAttributes redirectAttributes) {
        // Simulate updating cart logic
        System.out.println("Updating cart with: " + cartRequest.getProductId() + ", quantity: " + cartRequest.getQuantity());
        redirectAttributes.addFlashAttribute("message", "Cart updated.");
        return "redirect:/cart"; // Forward 'update' path="/cart.do?method=view" redirect="true"
    }

    // 5. Checkout Processing Action
    @GetMapping("/checkout")
    public String showCheckoutForm(Model model) {
        // Assuming a CheckoutRequest DTO, though not explicitly defined by a form-bean in original XML for this action
        model.addAttribute("checkoutRequest", new Object()); // Placeholder, could be a CheckoutRequest DTO
        return "pages/checkout"; // Forward 'form' path="/pages/checkout.jsp"
    }

    @PostMapping("/checkout")
    public String processCheckout(Model model, RedirectAttributes redirectAttributes) {
        // Simulate checkout processing
        boolean success = true; // Placeholder for actual business logic result
        if (success) {
            redirectAttributes.addFlashAttribute("orderConfirmation", "Your order has been placed successfully!");
            return "redirect:/orders"; // Forward 'success' path="/pages/orders.jsp"
        } else {
            model.addAttribute("errorMessage", "Checkout failed. Please try again.");
            return "pages/checkout"; // Forward 'failure' path="/pages/checkout.jsp"
        }
    }

    // 6. Order History Display Action
    @GetMapping("/orders")
    public String listOrders(Model model) {
        // Simulate fetching user's order history
        model.addAttribute("orders", "[Order #101, Order #102]");
        return "pages/orders"; // Forward 'success' path="/pages/orders.jsp"
    }

    // 7. Administration Dashboard Action
    @GetMapping("/admin")
    public String showAdminDashboard(Model model) {
        // In a real app, this would be secured (e.g., Spring Security)
        boolean authorized = true; // Simulate authorization
        if (authorized) {
            model.addAttribute("adminInfo", "System statistics, user management options, etc.");
            return "pages/admin"; // Forward 'dashboard' path="/pages/admin.jsp"
        } else {
            // If not authorized, redirect to login
            return "redirect:/login"; // Forward 'unauthorized' path="/pages/login.jsp"
        }
    }

    // 8. Feedback/Contact Submission Action
    @GetMapping("/feedback")
    public String showFeedbackForm(Model model) {
        model.addAttribute("feedbackRequest", new FeedbackRequest());
        return "pages/feedback"; // Corresponds to input="/pages/feedback.jsp"
    }

    @PostMapping("/feedback")
    public String submitFeedback(@Valid @ModelAttribute("feedbackRequest") FeedbackRequest feedbackRequest, BindingResult bindingResult, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "pages/feedback"; // Forward 'failure' on validation error
        }
        // Simulate feedback submission logic
        System.out.println("Feedback received from " + feedbackRequest.getEmail() + ": " + feedbackRequest.getMessage());
        redirectAttributes.addFlashAttribute("successMessage", "Thank you for your feedback!");
        return "pages/feedback_success"; // Forward 'success' path="/pages/feedback_success.jsp"
    }

    // Placeholder DTOs - these would be in src/main/java/com/modern/app/dto
    // For brevity, included here as inner static classes, but should be separate files.

    /**
     * Represents the data for a login request.
     */
    public static class LoginRequest {
        @jakarta.validation.constraints.NotBlank(message = "Username cannot be empty")
        private String username;
        @jakarta.validation.constraints.NotBlank(message = "Password cannot be empty")
        private String password;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    /**
     * Represents the data for user registration/profile update.
     */
    public static class UserRequest {
        @jakarta.validation.constraints.NotBlank(message = "Username is required")
        @jakarta.validation.constraints.Size(min = 3, max = 20, message = "Username must be between 3 and 20 characters")
        private String username;

        @jakarta.validation.constraints.NotBlank(message = "Password is required")
        @jakarta.validation.constraints.Size(min = 6, message = "Password must be at least 6 characters")
        private String password;

        @jakarta.validation.constraints.Email(message = "Invalid email format")
        @jakarta.validation.constraints.NotBlank(message = "Email is required")
        private String email;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }

    /**
     * Represents data for product-related operations (e.g., product search criteria).
     */
    public static class ProductRequest {
        private String searchTerm;

        public String getSearchTerm() { return searchTerm; }
        public void setSearchTerm(String searchTerm) { this.searchTerm = searchTerm; }
    }

    /**
     * Represents data for shopping cart updates.
     */
    public static class CartRequest {
        private Long productId;
        private Integer quantity;

        public Long getProductId() { return productId; }
        public void setProductId(Long productId) { this.productId = productId; }
        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }
    }

    /**
     * Represents data for feedback submission.
     */
    public static class FeedbackRequest {
        @jakarta.validation.constraints.NotBlank(message = "Name cannot be empty")
        private String name;
        @jakarta.validation.constraints.Email(message = "Invalid email format")
        @jakarta.validation.constraints.NotBlank(message = "Email cannot be empty")
        private String email;
        @jakarta.validation.constraints.NotBlank(message = "Message cannot be empty")
        @jakarta.validation.constraints.Size(min = 10, max = 500, message = "Message must be between 10 and 500 characters")
        private String message;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }
}
