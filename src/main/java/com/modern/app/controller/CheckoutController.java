package com.modern.app.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import javax.servlet.http.HttpSession;
import java.util.Map;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    private static final Logger logger = LoggerFactory.getLogger(CheckoutController.class);

    @PostMapping
    public String processCheckout(HttpSession session, Model model) {

        // Check if user is logged in
        if (session == null || session.getAttribute("user") == null) {
            model.addAttribute("checkoutError", "You must login to complete checkout.");
            return "checkout-failure"; // Maps to src/main/resources/templates/checkout-failure.html
        }

        // Check if cart is empty
        @SuppressWarnings("unchecked")
        Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            model.addAttribute("checkoutError", "Your shopping cart is currently empty.");
            return "checkout-failure"; // Maps to src/main/resources/templates/checkout-failure.html
        }

        // Simulate payment and fulfillment processing
        String username = (String) session.getAttribute("user");
        logger.info("Processing payment & fulfillment for user: {}", username);
        // In a real application, this would involve calling a service layer for business logic
        // e.g., orderService.processOrder(username, cart);

        // Successful purchase - clear cart and record order details
        session.removeAttribute("cart");
        model.addAttribute("orderStatus", "SUCCESS");
        model.addAttribute("orderNumber", "ORD-" + System.currentTimeMillis() % 1000000);

        return "checkout-success"; // Maps to src/main/resources/templates/checkout-success.html
    }
}