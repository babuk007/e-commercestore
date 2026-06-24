package com.modern.app.controller;

import com.modern.app.service.CheckoutService;
import com.modern.app.service.CheckoutService.CheckoutResult;
import lombok.RequiredArgsConstructor;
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
@RequiredArgsConstructor
public class CheckoutController {

    private static final Logger log = LoggerFactory.getLogger(CheckoutController.class);
    private final CheckoutService checkoutService;

    @PostMapping
    public String processCheckout(HttpSession session, Model model) {
        String user = (String) session.getAttribute("user");
        if (user == null) {
            log.warn("Checkout attempted by unauthenticated user.");
            model.addAttribute("checkoutError", "You must login to complete checkout.");
            return "checkout-failure";
        }

        @SuppressWarnings("unchecked")
        Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            log.warn("Checkout attempted with empty cart for user: {}", user);
            model.addAttribute("checkoutError", "Your shopping cart is currently empty.");
            return "checkout-failure";
        }

        try {
            log.info("Initiating checkout process for user: {}", user);
            CheckoutResult result = checkoutService.processCheckout(user, cart);

            // Successful purchase - clear cart and record order
            session.removeAttribute("cart");
            model.addAttribute("orderStatus", result.status());
            model.addAttribute("orderNumber", result.orderNumber());
            log.info("Checkout successful for user: {}. Order Number: {}", user, result.orderNumber());
            return "checkout-success";
        } catch (Exception e) {
            log.error("Checkout failed for user: {}", user, e);
            model.addAttribute("checkoutError", "An error occurred during checkout. Please try again.");
            return "checkout-failure";
        }
    }
}

---
package com.modern.app.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CheckoutService {

    private static final Logger log = LoggerFactory.getLogger(CheckoutService.class);

    public record CheckoutResult(String orderNumber, String status) {}

    public CheckoutResult processCheckout(String username, Map<String, Integer> cart) {
        log.info("Processing payment & fulfillment for user: {}", username);

        // Simulate payment and order fulfillment logic
        // In a real application, this would involve calling external payment gateways,
        // updating inventory, and persisting order details to a database.
        try {
            Thread.sleep(100); // Simulate some work
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Payment processing interrupted", e);
            throw new RuntimeException("Payment processing interrupted", e);
        }

        // Generate a simple order number
        String orderNumber = "ORD-" + (System.currentTimeMillis() % 1000000);

        log.info("Payment processed and fulfillment initiated for user: {}. Order number: {}", username, orderNumber);

        // Return a result object containing order details
        return new CheckoutResult(orderNumber, "SUCCESS");
    }
}
