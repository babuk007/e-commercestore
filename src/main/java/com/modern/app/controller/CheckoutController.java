package com.modern.app.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttribute;
import javax.servlet.http.HttpSession;
import java.util.Map;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    private static final Logger logger = LoggerFactory.getLogger(CheckoutController.class);

    @PostMapping
    public String processCheckout(
            @SessionAttribute(name = "user", required = false) String user,
            @SessionAttribute(name = "cart", required = false) Map<String, Integer> cart,
            Model model,
            HttpSession session) {

        if (user == null) {
            model.addAttribute("checkoutError", "You must login to complete checkout.");
            return "checkout-failure";
        }

        if (cart == null || cart.isEmpty()) {
            model.addAttribute("checkoutError", "Your shopping cart is currently empty.");
            return "checkout-failure";
        }

        logger.info("Processing payment & legacy fulfillment for user: {}", user);
        
        // Successful purchase - clear cart and record order
        session.removeAttribute("cart");

        model.addAttribute("orderStatus", "SUCCESS");
        model.addAttribute("orderNumber", "ORD-" + System.currentTimeMillis() % 1000000);

        return "checkout-success";
    }
}
