package com.modern.app.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/cart") // Base path for cart operations
public class CartController {

    // Handles GET requests to display the shopping cart
    @GetMapping
    public String viewCart(HttpSession session, Model model) {
        @SuppressWarnings("unchecked")
        Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");
        if (cart == null) {
            cart = new HashMap<>();
            session.setAttribute("cart", cart);
        }
        // Add the cart to the model so it can be rendered by the view template
        model.addAttribute("cart", cart);
        return "cartView"; // Assumes a view template named 'cartView' (e.g., cartView.html or cartView.jsp)
    }

    // Handles POST requests to update the shopping cart (add, remove, update items)
    @PostMapping("/update") // Specific endpoint for cart updates
    public String updateCart(
            @RequestParam String itemId,
            @RequestParam(required = false, defaultValue = "add") String method, // Default to 'add' if not specified
            @RequestParam(required = false, defaultValue = "1") int quantity, // Default quantity to 1 if not specified
            HttpSession session) {

        @SuppressWarnings("unchecked")
        Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");
        if (cart == null) {
            cart = new HashMap<>();
            session.setAttribute("cart", cart);
        }

        // Apply business logic based on the update method
        switch (method) {
            case "add":
                int currentQtyAdd = cart.getOrDefault(itemId, 0);
                cart.put(itemId, currentQtyAdd + (quantity > 0 ? quantity : 1));
                break;
            case "remove":
                cart.remove(itemId);
                break;
            case "update":
                if (quantity <= 0) {
                    cart.remove(itemId);
                } else {
                    cart.put(itemId, quantity);
                }
                break;
            default:
                // Optionally log an unknown method or throw an exception
                System.err.println("Unknown cart update method: " + method);
                break;
        }

        // Redirect to the cart view to show updated contents (POST-redirect-GET pattern)
        return "redirect:/cart";
    }
}