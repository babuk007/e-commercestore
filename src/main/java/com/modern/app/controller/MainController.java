package com.modern.app.controller;

import com.modern.app.dto.CartForm;
import com.modern.app.dto.CheckoutForm;
import com.modern.app.dto.FeedbackForm;
import com.modern.app.dto.LoginForm;
import com.modern.app.dto.ProductForm;
import com.modern.app.dto.UserForm;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Note: All DTO (Data Transfer Object) classes (e.g., LoginForm, UserForm, etc.)
// would be defined in separate files under a package like com.modern.app.dto.
// For brevity and adherence to the single-file output, they are imported here.

@Controller
public class MainController {

    // --- Global Forwards --- (Implicitly handled by Spring MVC view resolution or specific mappings)

    // welcome: /index.jsp
    @GetMapping("/")
    public String welcome() {
        return "index"; // Assumes a view resolver configured for /WEB-INF/jsp/index.jsp or similar
    }

    // error: /pages/error.jsp
    // Spring Boot provides default error handling. For custom error pages, configure MvcErrorViewResolver
    // or an @ExceptionHandler. A simple mapping can be added for direct access.
    @GetMapping("/error")
    public String showErrorPage() {
        return "pages/error";
    }

    // --- Action Mappings ---

    // 1. Login Action: /login
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("loginForm", new LoginForm());
        return "pages/login";
    }

    @PostMapping("/login")
    public String processLogin(@Valid @ModelAttribute("loginForm") LoginForm loginForm, BindingResult result) {
        if (result.hasErrors()) {
            // Failure: return to login page with errors
            return "pages/login";
        }
        // Simulate login success logic
        boolean loginSuccessful = "user".equals(loginForm.getUsername()) && "password".equals(loginForm.getPassword());
        if (loginSuccessful) {
            // Success: redirect to products page
            return "redirect:/products";
        } else {
            // Failure: add a global error and return to login page
            result.reject("login.failed", "Invalid username or password.");
            return "pages/login";
        }
    }

    // 2. User Registration/Profile Action: /register
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("userForm", new UserForm());
        return "pages/register";
    }

    @PostMapping("/register")
    public String processRegistration(@Valid @ModelAttribute("userForm") UserForm userForm, BindingResult result) {
        if (result.hasErrors()) {
            // Failure: return to register page with errors
            return "pages/register";
        }
        // Simulate user registration logic
        // Success: redirect to login page
        return "redirect:/login";
    }

    // 3. Product Browsing Action: /products
    @GetMapping("/products")
    public String listProducts(Model model, @ModelAttribute("productForm") ProductForm productForm) {
        // Simulate fetching a list of products
        model.addAttribute("products", "List of Products"); // Placeholder
        // Forward: list -> /pages/products.jsp
        return "pages/products";
    }

    @GetMapping("/products/{id}")
    public String getProductDetail(@PathVariable("id") Long productId, Model model) {
        // Simulate fetching product details
        model.addAttribute("productId", productId);
        model.addAttribute("productDetail", "Details for product " + productId); // Placeholder
        // Forward: detail -> /pages/product_detail.jsp
        return "pages/product_detail";
    }

    // 4. Shopping Cart Management Action: /cart
    @GetMapping("/cart")
    public String viewCart(Model model) {
        // Simulate fetching cart contents
        model.addAttribute("cartItems", "Current Cart Items"); // Placeholder
        // Forward: view -> /pages/cart.jsp
        return "pages/cart";
    }

    @PostMapping("/cart/update") // Or use @RequestMapping with a 'method' parameter for a single endpoint
    public String updateCart(@ModelAttribute("cartForm") CartForm cartForm, RedirectAttributes redirectAttributes) {
        // Simulate cart update logic (add, remove, change quantity)
        // After update, redirect to view cart
        // Forward: update -> /cart.do?method=view (redirect)
        redirectAttributes.addFlashAttribute("message", "Cart updated successfully!");
        return "redirect:/cart";
    }

    // 5. Checkout Processing Action: /checkout
    @GetMapping("/checkout")
    public String showCheckoutForm(Model model) {
        model.addAttribute("checkoutForm", new CheckoutForm());
        // Forward: form -> /pages/checkout.jsp
        return "pages/checkout";
    }

    @PostMapping("/checkout")
    public String processCheckout(@Valid @ModelAttribute("checkoutForm") CheckoutForm checkoutForm, BindingResult result) {
        if (result.hasErrors()) {
            // Failure: return to checkout page with errors
            return "pages/checkout";
        }
        // Simulate checkout processing logic
        // Success: redirect to orders page
        return "redirect:/orders";
    }

    // 6. Order History Display Action: /orders
    @GetMapping("/orders")
    public String viewOrderHistory(Model model) {
        // Simulate fetching order history
        model.addAttribute("orderList", "User's Order History"); // Placeholder
        // Forward: success -> /pages/orders.jsp
        return "pages/orders";
    }

    // 7. Administration Dashboard Action: /admin
    @GetMapping("/admin")
    public String showAdminDashboard(Model model) {
        // Simulate authorization check (e.g., using Spring Security)
        boolean authorized = true; // Placeholder
        if (authorized) {
            model.addAttribute("dashboardInfo", "Admin Dashboard Data"); // Placeholder
            // Forward: dashboard -> /pages/admin.jsp
            return "pages/admin";
        } else {
            // Forward: unauthorized -> /pages/login.jsp
            return "redirect:/login"; // Redirect to login page for unauthorized access
        }
    }

    // 8. Feedback/Contact Submission Action: /feedback
    @GetMapping("/feedback")
    public String showFeedbackForm(Model model) {
        model.addAttribute("feedbackForm", new FeedbackForm());
        return "pages/feedback";
    }

    @PostMapping("/feedback")
    public String processFeedback(@Valid @ModelAttribute("feedbackForm") FeedbackForm feedbackForm, BindingResult result) {
        if (result.hasErrors()) {
            // Failure: return to feedback page with errors
            return "pages/feedback";
        }
        // Simulate feedback submission logic
        // Success: redirect to feedback success page
        return "redirect:/feedback/success";
    }

    @GetMapping("/feedback/success")
    public String showFeedbackSuccess() {
        return "pages/feedback_success";
    }
}