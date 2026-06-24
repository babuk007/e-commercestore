package com.modern.app.controller;

import com.modern.app.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

// Mark this class as a Spring Controller handling web requests
@Controller
// All requests to this controller will be prefixed with /cart
@RequestMapping("/cart")
// Automatically injects final fields via constructor (Lombok)
@RequiredArgsConstructor
// Binds the model attribute named "cart" to the HTTP session
@SessionAttributes("cart")
public class CartController {

    private final CartService cartService;

    /**
     * Initializes the "cart" attribute in the model (and session) if it does not already exist.
     * This method is invoked before any @RequestMapping method if the session attribute is not present.
     * @return An empty HashMap representing the shopping cart.
     */
    @ModelAttribute("cart")
    public Map<String, Integer> initializeCart() {
        return new HashMap<>();
    }

    /**
     * Handles GET requests to display the current contents of the shopping cart.
     * The cart is retrieved from the session via @ModelAttribute("cart").
     * @param cart The shopping cart (managed in session).
     * @param model The Spring Model to add attributes for the view.
     * @return The name of the view template (e.g., "cartView.html").
     */
    @GetMapping
    public String viewCart(@ModelAttribute("cart") Map<String, Integer> cart, Model model) {
        model.addAttribute("cartItems", cart);
        return "cartView"; // Renders 'src/main/resources/templates/cartView.html' or similar
    }

    /**
     * Handles POST requests to update the shopping cart (add, remove, or modify items).
     * This method replicates the business logic from the original Struts Action.
     * @param cart The shopping cart (managed in session).
     * @param itemId The ID of the item to update (required).
     * @param updateMethod The method of update (e.g., "add", "remove", "update") (required).
     * @param quantity The quantity of the item (defaults to 1 if not provided).
     * @return A redirect to the cart view to prevent double submission and display updates.
     */
    @PostMapping("/update")
    public String updateCart(
            @ModelAttribute("cart") Map<String, Integer> cart,
            @RequestParam("itemId") String itemId,
            @RequestParam("method") String updateMethod,
            @RequestParam(name = "quantity", defaultValue = "1") int quantity) {

        // Delegate the business logic to the CartService
        cartService.updateCart(cart, itemId, updateMethod, quantity);

        // Redirect to the cart view to show updated contents and prevent double submission (PRG pattern)
        return "redirect:/cart";
    }
}
