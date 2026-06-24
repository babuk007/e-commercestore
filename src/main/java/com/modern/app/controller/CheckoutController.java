package com.modern.app.controller;

import java.util.Map;
import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    @SuppressWarnings("unchecked")
    @PostMapping
    public String processCheckout(HttpSession session, Model model) {
        if (session == null || session.getAttribute("user") == null) {
            model.addAttribute("checkoutError", "You must login to complete checkout.");
            return "failure"; // Assumes 'failure.html' or similar template
        }

        Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            model.addAttribute("checkoutError", "Your shopping cart is currently empty.");
            return "failure"; // Assumes 'failure.html' or similar template
        }

        System.out.println("Processing payment & legacy fulfillment for user: " + session.getAttribute("user"));
        
        // Successful purchase - clear cart and record order
        session.removeAttribute("cart");
        model.addAttribute("orderStatus", "SUCCESS");
        model.addAttribute("orderNumber", "ORD-" + System.currentTimeMillis() % 1000000);

        return "success"; // Assumes 'success.html' or similar template
    }
}