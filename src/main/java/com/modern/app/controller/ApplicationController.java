package com.modern.app.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// In a real application, these DTOs would be in a separate package, e.g., com.modern.app.dto
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
class LoginForm {
    @NotBlank(message = "Username cannot be empty")
    private String username;
    @NotBlank(message = "Password cannot be empty")
    private String password;
    // Dummy validation for demonstration. Real validation would involve a service.
    public boolean isValid() {
        return "user".equals(username) && "pass".equals(password);
    }
}

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
class UserForm {
    @NotBlank(message = "Username cannot be empty")
    private String username;
    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Invalid email format")
    private String email;
    @NotBlank(message = "Password cannot be empty")
    @Size(min = 6, message = "Password must be at least 6 characters long")
    private String password;
}

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
class ProductForm {
    private String productId;
    private String name;
    private String description;
    private double price;
}

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
class CartForm {
    @NotBlank(message = "Item ID cannot be empty")
    private String itemId;
    private int quantity;
}

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
class FeedbackForm {
    @NotBlank(message = "Name cannot be empty")
    private String name;
    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Invalid email format")
    private String email;
    @NotBlank(message = "Subject cannot be empty")
    private String subject;
    @NotBlank(message = "Message cannot be empty")
    private String message;
}

@Controller
public class ApplicationController {

    // Simulating a product service/repository for demonstration
    private static List<ProductForm> dummyProducts = new ArrayList<>();
    static {
        dummyProducts.add(new ProductForm("P001", "Laptop", "High-performance laptop", 1200.00));
        dummyProducts.add(new ProductForm("P002", "Mouse", "Wireless ergonomic mouse", 25.00));
    }

    // --- Global Forwards ---

    @GetMapping("/")
    public String welcome() {
        return "index"; // Maps to /index.jsp
    }

    // For robust error handling, Spring Boot's default error mechanism or a custom ErrorController should be used.
    @GetMapping("/error")
    public String errorPage() {
        return "pages/error"; // Maps to /pages/error.jsp
    }

    // --- Action Mappings ---

    // 1. Login Action
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        // Ensure the form object is present for the initial display or after a redirect
        if (!model.containsAttribute("loginForm")) {
            model.addAttribute("loginForm", new LoginForm());
        }
        return "pages/login"; // Maps to /pages/login.jsp (input page)
    }

    @PostMapping("/login")
    public String processLogin(@Valid @ModelAttribute LoginForm loginForm, BindingResult result, Model model) {
        if (result.hasErrors() || !loginForm.isValid()) {
            model.addAttribute("loginForm", loginForm); // Retain submitted data on error
            return "pages/login"; // Return to login page on failure
        }
        // Simulate successful login logic (e.g., via a SecurityService)
        return "redirect:/products"; // Redirect to products page on success
    }

    // 2. User Registration/Profile Action
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        if (!model.containsAttribute("userForm")) {
            model.addAttribute("userForm", new UserForm());
        }
        return "pages/register"; // Maps to /pages/register.jsp (input page)
    }

    @PostMapping("/register")
    public String processRegistration(@Valid @ModelAttribute UserForm userForm, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("userForm", userForm);
            return "pages/register"; // Return to registration page on failure
        }
        // Simulate user registration logic (e.g., save to a UserService)
        return "pages/login"; // Original forward was to login.jsp on success
    }

    // 3. Product Browsing Action
    @GetMapping("/products")
    public String listProducts(Model model) {
        model.addAttribute("products", dummyProducts); // Add products to the model
        return "pages/products"; // Maps to /pages/products.jsp (forward name="list")
    }

    @GetMapping("/products/{id}")
    public String productDetail(@PathVariable("id") String productId, Model model) {
        Optional<ProductForm> product = dummyProducts.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();
        if (product.isPresent()) {
            model.addAttribute("product", product.get());
            return "pages/product_detail"; // Maps to /pages/product_detail.jsp (forward name="detail")
        }
        // Handle product not found, e.g., redirect to product list or error page
        return "redirect:/products";
    }

    // 4. Shopping Cart Management Action
    @GetMapping("/cart")
    public String viewCart(Model model) {
        // Simulate fetching cart items from a CartService/session
        List<CartForm> cartItems = new ArrayList<>(); // Dummy cart items
        model.addAttribute("cartItems", cartItems);
        return "pages/cart"; // Maps to /pages/cart.jsp (forward name="view")
    }

    @PostMapping("/cart") // Changed path to /cart, HTTP method differentiates from GET
    public String updateCart(@ModelAttribute CartForm cartForm, RedirectAttributes redirectAttributes) {
        // Simulate updating cart logic (e.g., adding/removing items)
        redirectAttributes.addFlashAttribute("message", "Cart updated successfully!");
        return "redirect:/cart"; // Redirect to view cart (forward name="update", redirect="true")
    }

    // 5. Checkout Processing Action
    @GetMapping("/checkout")
    public String showCheckoutForm() {
        return "pages/checkout"; // Maps to /pages/checkout.jsp (forward name="form")
    }

    @PostMapping("/checkout")
    public String processCheckout() {
        // Simulate checkout processing logic (e.g., payment, order creation)
        boolean checkoutSuccess = true; // Dummy success/failure indicator
        if (checkoutSuccess) {
            return "pages/orders"; // Maps to /pages/orders.jsp (forward name="success")
        } else {
            return "pages/checkout"; // Return to checkout page on failure
        }
    }

    // 6. Order History Display Action
    @GetMapping("/orders")
    public String viewOrderHistory(Model model) {
        // Simulate fetching order history from an OrderService
        List<String> orders = new ArrayList<>(); // Dummy orders
        orders.add("Order #1001: 2023-01-15");
        orders.add("Order #1002: 2023-02-20");
        model.addAttribute("orders", orders);
        return "pages/orders"; // Maps to /pages/orders.jsp (forward name="success")
    }

    // 7. Administration Dashboard Action
    @GetMapping("/admin")
    public String viewAdminDashboard() {
        // In a real application, this path would be secured using Spring Security.
        // Unauthorized access would typically be handled by Spring Security's access denied mechanism.
        boolean isAdmin = true; // Dummy authorization check
        if (isAdmin) {
            return "pages/admin"; // Maps to /pages/admin.jsp (forward name="dashboard")
        } else {
            return "pages/login"; // Original forward name="unauthorized" path="/pages/login.jsp"
        }
    }

    // 8. Feedback/Contact Submission Action
    @GetMapping("/feedback")
    public String showFeedbackForm(Model model) {
        if (!model.containsAttribute("feedbackForm")) {
            model.addAttribute("feedbackForm", new FeedbackForm());
        }
        return "pages/feedback"; // Maps to /pages/feedback.jsp (input page)
    }

    @PostMapping("/feedback")
    public String submitFeedback(@Valid @ModelAttribute FeedbackForm feedbackForm, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("feedbackForm", feedbackForm);
            return "pages/feedback"; // Return to feedback page on failure
        }
        // Simulate feedback submission logic (e.g., send email via a FeedbackService)
        return "pages/feedback_success"; // Maps to /pages/feedback_success.jsp on success
    }
}
