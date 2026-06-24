package com.modern.app.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// --- DTO Definitions (Normally in separate files in com.modern.app.dto, but consolidated here for output constraint) ---
// For a production application, these would typically reside in their own files within a 'dto' package.
public class LoginForm {
    private String username;
    private String password;
    // Getters and Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}

public class UserForm {
    private String username;
    private String email;
    private String password;
    // Getters and Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}

public class ProductForm {
    private String searchKeyword;
    private Long productId;
    // Getters and Setters
    public String getSearchKeyword() { return searchKeyword; }
    public void setSearchKeyword(String searchKeyword) { this.searchKeyword = searchKeyword; }
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
}

public class CartForm {
    private Long productId;
    private Integer quantity;
    // Getters and Setters
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}

public class FeedbackForm {
    private String subject;
    private String message;
    private String email;
    // Getters and Setters
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
// --- End DTO Definitions ---


@Controller
public class MainApplicationController {

    // Global Forward: welcome (path="/index.jsp")
    @GetMapping("/")
    public String welcome() {
        return "index"; // Resolves to /WEB-INF/index.jsp based on ViewResolver configuration
    }

    // Global Forward: error (path="/pages/error.jsp")
    // Spring Boot provides a default /error mapping, but a custom one can be added.
    @GetMapping("/error")
    public String handleError() {
        return "pages/error"; // Resolves to /WEB-INF/pages/error.jsp
    }

    // 1. Login Action
    // Legacy: path="/login", name="loginForm", scope="request", input="/pages/login.jsp", validate="true"
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("loginForm", new LoginForm()); // Prepare a new form object for the view
        return "pages/login"; // Corresponds to Struts 'input' path
    }

    @PostMapping("/login")
    public String processLogin(@Valid @ModelAttribute("loginForm") LoginForm loginForm,
                               BindingResult bindingResult,
                               Model model) {
        // In a real application, LoginForm fields would have validation annotations (e.g., @NotBlank, @Size)
        if (bindingResult.hasErrors()) {
            return "pages/login"; // Return to input path on validation failure
        }

        // Simulate business logic (e.g., calling a UserService)
        boolean loginSuccess = "user".equals(loginForm.getUsername()) && "password".equals(loginForm.getPassword());

        if (loginSuccess) {
            // Forward name="success" path="/pages/products.jsp"
            return "redirect:/products"; // Use redirect for Post/Redirect/Get pattern
        } else {
            // Forward name="failure" path="/pages/login.jsp"
            model.addAttribute("errorMessage", "Invalid username or password.");
            return "pages/login";
        }
    }

    // 2. User Registration/Profile Action
    // Legacy: path="/register", name="userForm", scope="request", input="/pages/register.jsp", validate="true"
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("userForm", new UserForm());
        return "pages/register";
    }

    @PostMapping("/register")
    public String processRegistration(@Valid @ModelAttribute("userForm") UserForm userForm,
                                      BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "pages/register"; // Return to input path on validation failure
        }

        // Simulate business logic (e.g., calling a UserService to register user)

        // Forward name="success" path="/pages/login.jsp"
        return "redirect:/login?registrationSuccess=true"; // Redirect after successful registration
    }

    // 3. Product Browsing Action
    // Legacy: path="/products", type="com.legacy.app.action.ProductAction", name="productForm", scope="request"
    @GetMapping("/products")
    public String listProducts(@ModelAttribute("productForm") ProductForm productForm, Model model) {
        // Simulate service call to get product list
        model.addAttribute("products", java.util.Arrays.asList("Laptop", "Mouse", "Keyboard"));
        return "pages/products"; // Corresponds to "list" forward path="/pages/products.jsp"
    }

    @GetMapping("/products/detail")
    public String productDetail(@RequestParam(value = "productId", required = false) Long productId, Model model) {
        // Simulate fetching product detail based on productId
        if (productId != null) {
            model.addAttribute("product", "Details for Product ID: " + productId);
        } else {
            model.addAttribute("product", "No product ID provided.");
        }
        return "pages/product_detail"; // Corresponds to "detail" forward path="/pages/product_detail.jsp"
    }


    // 4. Shopping Cart Management Action
    // Legacy: path="/cart", type="com.legacy.app.action.CartAction", name="cartForm", scope="request"
    @GetMapping("/cart")
    public String viewCart(Model model) {
        // Simulate service call to get cart items
        model.addAttribute("cartItems", java.util.Arrays.asList("Item A (Qty: 2)", "Item B (Qty: 1)"));
        return "pages/cart"; // Corresponds to "view" forward path="/pages/cart.jsp"
    }

    @PostMapping("/cart/update") // Assuming an update operation would be a POST request
    public String updateCart(@ModelAttribute("cartForm") CartForm cartForm, RedirectAttributes redirectAttributes) {
        // Simulate cart update logic using cartForm data

        // Forward name="update" path="/cart.do?method=view" redirect="true"
        redirectAttributes.addFlashAttribute("message", "Cart updated successfully!");
        return "redirect:/cart"; // Redirect to view cart page
    }


    // 5. Checkout Processing Action
    // Legacy: path="/checkout", type="com.legacy.app.action.CheckoutAction", scope="request"
    @GetMapping("/checkout")
    public String showCheckoutForm(Model model) {
        // Prepare data needed for the checkout form
        model.addAttribute("checkoutDetails", "Shipping details, payment info, etc.");
        return "pages/checkout"; // Corresponds to "form" forward path="/pages/checkout.jsp"
    }

    @PostMapping("/checkout")
    public String processCheckout(Model model) { // No specific form bean was defined in legacy XML for checkout post
        // Simulate checkout processing logic (e.g., calling an OrderService)
        boolean checkoutSuccess = true; // Placeholder for actual logic

        if (checkoutSuccess) {
            // Forward name="success" path="/pages/orders.jsp"
            return "redirect:/orders?checkoutStatus=success";
        } else {
            // Forward name="failure" path="/pages/checkout.jsp"
            model.addAttribute("errorMessage", "Checkout failed. Please try again.");
            return "pages/checkout";
        }
    }

    // 6. Order History Display Action
    // Legacy: path="/orders", type="com.legacy.app.action.OrderHistoryAction", scope="request"
    @GetMapping("/orders")
    public String viewOrderHistory(Model model) {
        // Simulate fetching order history from a service
        model.addAttribute("orderHistory", java.util.Arrays.asList("Order #1001", "Order #1002"));
        return "pages/orders"; // Corresponds to "success" forward path="/pages/orders.jsp"
    }

    // 7. Administration Dashboard Action
    // Legacy: path="/admin", type="com.legacy.app.action.AdminDashboardAction", scope="request"
    @GetMapping("/admin")
    public String viewAdminDashboard(Model model) {
        // Simulate authorization logic (e.g., using Spring Security's @PreAuthorize("hasRole('ADMIN')"))
        boolean isAdmin = true; // Placeholder for actual authorization check

        if (isAdmin) {
            model.addAttribute("adminData", "Welcome to Admin Dashboard!");
            return "pages/admin"; // Corresponds to "dashboard" forward path="/pages/admin.jsp"
        } else {
            // Forward name="unauthorized" path="/pages/login.jsp"
            return "redirect:/login?unauthorized=true";
        }
    }

    // 8. Feedback/Contact Submission Action
    // Legacy: path="/feedback", name="feedbackForm", scope="request", input="/pages/feedback.jsp", validate="true"
    @GetMapping("/feedback")
    public String showFeedbackForm(Model model) {
        model.addAttribute("feedbackForm", new FeedbackForm());
        return "pages/feedback";
    }

    @PostMapping("/feedback")
    public String submitFeedback(@Valid @ModelAttribute("feedbackForm") FeedbackForm feedbackForm,
                                 BindingResult bindingResult,
                                 Model model) {
        if (bindingResult.hasErrors()) {
            return "pages/feedback"; // Return to input path on validation failure
        }

        // Simulate feedback submission logic (e.g., calling a FeedbackService)

        // Forward name="success" path="/pages/feedback_success.jsp"
        return "pages/feedback_success";
    }
}
