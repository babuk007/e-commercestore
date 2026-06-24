package com.modern.app.controller;

import com.modern.app.dto.CartRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/cart")
@SessionAttributes("cart")
public class CartController {

    /**
     * Initializes the cart if it's not already in the session.
     * This method will be invoked before any handler method if 'cart' attribute is not present in the session.
     * @return An empty HashMap representing the cart.
     */
    @ModelAttribute("cart")
    public Map<String, Integer> initializeCart() {
        return new HashMap<>();
    }

    /**
     * Displays the current items in the cart.
     * This method handles GET requests to /cart.
     * @param cart The session-scoped cart map.
     * @param model The Spring Model to add attributes for the view.
     * @return The name of the view template (e.g., "cartView.html").
     */
    @GetMapping
    public String viewCart(@ModelAttribute("cart") Map<String, Integer> cart, Model model) {
        model.addAttribute("cartItems", cart);
        return "cartView"; // Renders src/main/resources/templates/cartView.html (Thymeleaf example)
    }

    /**
     * Processes updates to the cart (add, remove, update item quantity).
     * This method handles POST requests to /cart.
     * @param cart The session-scoped cart map.
     * @param cartRequest DTO containing item details and update method from the form.
     * @return A redirect to the /cart URL to prevent duplicate form submissions (Post/Redirect/Get pattern).
     */
    @PostMapping
    public String processCart(@ModelAttribute("cart") Map<String, Integer> cart, @ModelAttribute CartRequest cartRequest) {

        if (cartRequest != null && cartRequest.getItemId() != null) {
            String itemId = cartRequest.getItemId();
            String method = cartRequest.getUpdateMethod();
            int qty = cartRequest.getQuantity();

            if ("add".equals(method)) {
                int currentQty = cart.containsKey(itemId) ? cart.get(itemId) : 0;
                cart.put(itemId, currentQty + (qty > 0 ? qty : 1));
            } else if ("remove".equals(method)) {
                cart.remove(itemId);
            } else if ("update".equals(method)) {
                if (qty <= 0) {
                    cart.remove(itemId);
                } else {
                    cart.put(itemId, qty);
                }
            }
        }

        return "redirect:/cart";
    }
}
