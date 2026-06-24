package com.modern.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

/**
 * Modernized Spring Boot Controller replacing the legacy Struts CartAction.
 * This controller handles displaying and updating the shopping cart.
 */
@Controller
@RequestMapping("/cart")
public class CartController {

    /**
     * Handles displaying the current state of the shopping cart.
     * This method is equivalent to the view forward in the legacy Struts action after any cart operations.
     *
     * @param session The current HTTP session to retrieve cart data.
     * @param model   The model to pass cart data to the view.
     * @return The logical name of the view template to render the cart.
     */
    @GetMapping
    public String viewCart(HttpSession session, Map<String, Object> model) {
        // Retrieve or initialize the cart from the session. Using 'var' for local variable type inference (Java 10+).
        @SuppressWarnings("unchecked")
        var cart = (Map<String, Integer>) session.getAttribute("cart");
        if (cart == null) {
            cart = new HashMap<>();
            session.setAttribute("cart", cart);
        }
        model.put("cart", cart); // Make the cart available to the Thymeleaf/JSP view
        return "cartView"; // Assumes a view template named 'cartView' (e.g., cartView.html or cartView.jsp)
    }

    /**
     * Handles updating items in the shopping cart based on user actions (add, remove, update).
     * This method directly replaces the business logic found in the execute method of the legacy CartAction.
     *
     * @param itemId       The ID of the item to be modified.
     * @param updateMethod The method of update (e.g., "add", "remove", "update").
     * @param quantity     The quantity for the item (defaults to 1 if not provided, or used for "update" method).
     * @param session      The current HTTP session to store and retrieve cart data.
     * @return A redirect instruction to display the updated cart.
     */
    @PostMapping
    public String updateCart(
            @RequestParam String itemId,
            @RequestParam String updateMethod,
            @RequestParam(defaultValue = "1") int quantity, // Default to 1 if quantity is not explicitly provided
            HttpSession session) {

        @SuppressWarnings("unchecked")
        var cart = (Map<String, Integer>) session.getAttribute("cart");
        if (cart == null) {
            cart = new HashMap<>();
            session.setAttribute("cart", cart);
        }

        // Business logic migrated from the original Struts Action
        if ("add".equals(updateMethod)) {
            // Using Map.getOrDefault for cleaner handling of non-existent keys (Java 8+)
            int currentQty = cart.getOrDefault(itemId, 0);
            cart.put(itemId, currentQty + (quantity > 0 ? quantity : 1));
        } else if ("remove".equals(updateMethod)) {
            cart.remove(itemId);
        } else if ("update".equals(updateMethod)) {
            if (quantity <= 0) {
                cart.remove(itemId);
            } else {
                cart.put(itemId, quantity);
            }
        }
        
        // Redirect to the GET /cart endpoint to refresh and display the updated cart
        return "redirect:/cart";
    }
}