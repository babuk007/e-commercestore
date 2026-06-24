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
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/cart")
@RequiredArgsConstructor
@SessionAttributes("cart") // Declares 'cart' as a session-scoped model attribute
public class CartController {

    private final CartService cartService;

    /**
     * Initializes the 'cart' attribute in the session if it doesn't exist.
     * This method is invoked before any request handling method if 'cart' is not found in the session.
     *
     * @return A new HashMap representing an empty cart.
     */
    @ModelAttribute("cart")
    public Map<String, Integer> initializeCart() {
        return new HashMap<>();
    }

    /**
     * Handles POST requests to update the shopping cart.
     * This method is the Spring Boot equivalent of the Struts CartAction's execute method for modifying the cart.
     *
     * @param cart The session-scoped cart map, automatically managed by Spring.
     * @param request The DTO containing item ID, update method, and quantity, bound from request parameters.
     * @return A redirect string to the cart view page after the update.
     */
    @PostMapping("/update")
    public String updateCart(@ModelAttribute("cart") Map<String, Integer> cart,
                             CartUpdateRequest request) {
        // Delegate the business logic to the CartService
        cartService.updateCart(cart, request.getItemId(), request.getUpdateMethod(), request.getQuantity());

        // Redirect to the cart view to follow the POST-Redirect-GET pattern
        return "redirect:/cart/view";
    }

    /**
     * Handles GET requests to display the current shopping cart contents.
     * This serves as the 'view' forward from the original Struts Action.
     *
     * @param cart The session-scoped cart map.
     * @param model The Spring Model to add cart items for rendering in the view.
     * @return The name of the view template (e.g., "cartView.html" with Thymeleaf).
     */
    @GetMapping("/view")
    public String viewCart(@SessionAttribute("cart") Map<String, Integer> cart, Model model) {
        model.addAttribute("cartItems", cart); // Expose the cart to the view under the name 'cartItems'
        return "cartView"; // Renders src/main/resources/templates/cartView.html
    }
}
