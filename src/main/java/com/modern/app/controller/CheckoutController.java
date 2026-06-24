package com.modern.app.controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Map;

@Controller
@RequiredArgsConstructor
public class CheckoutController {

    private static final Logger log = LoggerFactory.getLogger(CheckoutController.class);

    @SuppressWarnings("unchecked")
    @PostMapping("/checkout")
    public String checkout(HttpSession session, Model model) {
        // Check if user is logged in
        if (session.getAttribute("user") == null) {
            model.addAttribute("checkoutError", "You must login to complete checkout.");
            return "checkout-failure"; // Maps to src/main/resources/templates/checkout-failure.html
        }

        // Retrieve and check shopping cart
        Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            model.addAttribute("checkoutError", "Your shopping cart is currently empty.");
            return "checkout-failure"; // Maps to src/main/resources/templates/checkout-failure.html
        }

        log.info("Processing payment & fulfillment for user: {}", session.getAttribute("user"));
        
        // Successful purchase - clear cart and record order
        session.removeAttribute("cart");
        model.addAttribute("orderStatus", "SUCCESS");
        model.addAttribute("orderNumber", "ORD-" + System.currentTimeMillis() % 1000000);

        return "checkout-success"; // Maps to src/main/resources/templates/checkout-success.html
    }
}
