package com.modern.app.controller;

import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    private static final Logger log = LoggerFactory.getLogger(CheckoutController.class);

    @PostMapping
    public String processCheckout(
            HttpSession session,
            Model model
    ) {
        // User login check
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            model.addAttribute("checkoutError", "You must login to complete checkout.");
            return "checkout-failure"; // Maps to a view, e.g., checkout-failure.html
        }

        // Cart check
        @SuppressWarnings("unchecked")
        Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            model.addAttribute("checkoutError", "Your shopping cart is currently empty.");
            return "checkout-failure"; // Maps to a view, e.g., checkout-failure.html
        }

        log.info("Processing payment & legacy fulfillment for user: {}", userObj);
        
        // Successful purchase - clear cart and record order
        session.removeAttribute("cart");
        model.addAttribute("orderStatus", "SUCCESS");
        model.addAttribute("orderNumber", "ORD-" + System.currentTimeMillis() % 1000000);

        return "checkout-success"; // Maps to a view, e.g., checkout-success.html
    }
}
