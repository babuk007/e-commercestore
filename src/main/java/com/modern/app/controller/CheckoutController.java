package com.modern.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import javax.servlet.http.HttpSession;
import java.util.Map;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    @PostMapping
    @SuppressWarnings("unchecked")
    public String processCheckout(HttpSession session, Model model) {
        Object user = session.getAttribute("user");
        if (user == null) {
            model.addAttribute("checkoutError", "You must login to complete checkout.");
            return "checkout-failure";
        }

        Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            model.addAttribute("checkoutError", "Your shopping cart is currently empty.");
            return "checkout-failure";
        }

        System.out.println("Processing payment & fulfillment for user: " + user);
        
        // Successful purchase - clear cart and record order
        session.removeAttribute("cart");
        model.addAttribute("orderStatus", "SUCCESS");
        model.addAttribute("orderNumber", "ORD-" + System.currentTimeMillis() % 1000000);

        return "checkout-success";
    }
}