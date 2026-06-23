package com.modern.app.controller;

import java.util.Map;
import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttribute;

@Controller
public class CheckoutController {

    @SuppressWarnings("unchecked")
    @PostMapping("/checkout")
    public String checkout(
            @SessionAttribute(value = "user", required = false) Object user,
            @SessionAttribute(value = "cart", required = false) Map<String, Integer> cart,
            Model model,
            HttpSession session) {

        if (user == null) {
            model.addAttribute("checkoutError", "You must login to complete checkout.");
            return "failure"; // Assumes a view named 'failure' (e.g., failure.html)
        }

        if (cart == null || cart.isEmpty()) {
            model.addAttribute("checkoutError", "Your shopping cart is currently empty.");
            return "failure"; // Assumes a view named 'failure' (e.g., failure.html)
        }

        System.out.println("Processing payment & modern fulfillment for user: " + user);
        
        // Successful purchase - clear cart and record order
        session.removeAttribute("cart");
        model.addAttribute("orderStatus", "SUCCESS");
        model.addAttribute("orderNumber", "ORD-" + System.currentTimeMillis() % 1000000);

        return "success"; // Assumes a view named 'success' (e.g., success.html)
    }
}