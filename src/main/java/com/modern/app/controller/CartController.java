package com.modern.app.controller;

import com.modern.app.dto.CartUpdateRequest;
import com.modern.app.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/cart")
@SessionAttributes("cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    /**
     * Initializes the cart in the session if it does not exist.
     * This method is called before any request handler method if 'cart' is not present in the session.
     */
    @ModelAttribute("cart")
    public Map<String, Integer> initializeCart() {
        return new HashMap<>();
    }

    /**
     * Handles requests to view the cart.
     * The 'cart' ModelAttribute will be automatically populated from the session.
     */
    @GetMapping("/view")
    public String viewCart(@ModelAttribute("cart") Map<String, Integer> cart, Model model) {
        // The 'cart' is already available in the model due to @SessionAttributes and @ModelAttribute
        // You can add other attributes to the model if needed for the view
        return "cartView"; // Corresponds to src/main/resources/templates/cartView.html (or cartView.jsp)
    }

    /**
     * Handles requests to update the cart (add, remove, update items).
     * The 'cart' ModelAttribute is automatically populated from the session.
     * The 'cartUpdateRequest' is bound from request parameters.
     */
    @PostMapping("/update")
    public String updateCart(@ModelAttribute("cart") Map<String, Integer> cart,
                             @ModelAttribute CartUpdateRequest cartUpdateRequest) {
        String itemId = cartUpdateRequest.getItemId();
        String method = cartUpdateRequest.getUpdateMethod();
        int qty = cartUpdateRequest.getQuantity();

        if (itemId != null) { // Only proceed if itemId is provided
            cartService.updateCart(cart, itemId, method, qty);
        }

        // After updating, redirect to the view page to show the current state of the cart
        // This follows the Post-Redirect-Get pattern.
        return "redirect:/cart/view";
    }
}

// --- Additional Modernized Files (not part of the primary 'modernized_code' but necessary for context) ---

// File: src/main/java/com/modern/app/dto/CartUpdateRequest.java
/*
package com.modern.app.dto;

import lombok.Data;

@Data // Generates getters, setters, equals, hashCode, and toString methods
public class CartUpdateRequest {
    private String itemId;
    private String updateMethod; // e.g., "add", "remove", "update"
    private int quantity;
}
*/

// File: src/main/java/com/modern/app/service/CartService.java
/*
package com.modern.app.service;

import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class CartService {

    public void updateCart(Map<String, Integer> cart, String itemId, String method, int qty) {
        if ("add".equals(method)) {
            // Add item: if item exists, increment quantity; otherwise, add with quantity (default 1 if qty < 1)
            int currentQty = cart.getOrDefault(itemId, 0);
            cart.put(itemId, currentQty + (qty > 0 ? qty : 1));
        } else if ("remove".equals(method)) {
            // Remove item: remove the item completely from the cart
            cart.remove(itemId);
        } else if ("update".equals(method)) {
            // Update item: if quantity is <= 0, remove item; otherwise, set to new quantity
            if (qty <= 0) {
                cart.remove(itemId);
            } else {
                cart.put(itemId, qty);
            }
        }
    }
}
*/