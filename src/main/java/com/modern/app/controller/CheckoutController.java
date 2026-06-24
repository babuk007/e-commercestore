package com.modern.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import javax.servlet.http.HttpSession;
import java.util.Map;

@Controller
@RequestMapping("/checkout") // Base mapping for checkout-related actions
public class CheckoutController {

    // In a real-world application, business logic for processing orders and payments
    // would be moved to dedicated service classes (e.g., OrderService, PaymentService)
    // and injected here via constructor injection. For this modernization, the original
    // logic remains within the controller as it was in the Struts Action.

    @PostMapping // This method handles POST requests to /checkout
    @SuppressWarnings("unchecked")
    public String completeCheckout(HttpSession session, Model model) {

        // Original business logic: User session validation
        // Injected HttpSession will always be non-null in Spring, so we only check the 'user' attribute.
        if (session.getAttribute("user") == null) {
            model.addAttribute("checkoutError", "You must login to complete checkout.");
            return "checkoutFailure"; // Returns the logical view name for a failed checkout
        }

        // Original business logic: Cart validation
        Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            model.addAttribute("checkoutError", "Your shopping cart is currently empty.");
            return "checkoutFailure"; // Returns the logical view name for a failed checkout
        }

        System.out.println("Processing payment & legacy fulfillment for user: " + session.getAttribute("user"));
        
        // Successful purchase - clear cart and record order
        session.removeAttribute("cart");
        model.addAttribute("orderStatus", "SUCCESS");
        model.addAttribute("orderNumber", "ORD-" + System.currentTimeMillis() % 1000000);

        return "checkoutSuccess"; // Returns the logical view name for a successful checkout
    }
}
