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
import javax.servlet.http.HttpSession;
import java.util.Map;

/**
 * Modernized Spring Boot controller for managing shopping cart operations.
 * This replaces the legacy Struts `CartAction`.
 */
@Controller
@RequestMapping("/cart")
@RequiredArgsConstructor // Lombok annotation for constructor injection of final fields
public class CartController {

    private final CartService cartService;

    /**
     * Handles GET requests to /cart, displaying the current state of the shopping cart.
     * This method corresponds to the 'view' forward in the original Struts Action and will
     * typically render a Thymeleaf or JSP template.
     *
     * @param session The current HTTP session to retrieve cart data.
     * @param model   The Spring Model to add attributes for the view.
     * @return The name of the view template (e.g., "cartView" which might resolve to `src/main/resources/templates/cartView.html`).
     */
    @GetMapping
    public String viewCart(HttpSession session, Model model) {
        // Delegate to CartService to get or initialize the cart from the session.
        Map<String, Integer> cart = cartService.getCart(session);
        // Add the cart to the model so it can be rendered by the view.
        model.addAttribute("cart", cart);
        return "cartView";
    }

    /**
     * Handles POST requests to /cart/update, processing cart modifications (add, remove, update).
     * This method encapsulates the business logic previously found in `CartAction.execute`.
     *
     * @param request A DTO capturing the item ID, update method, and quantity from the request parameters.
     * @param session The current HTTP session for cart persistence.
     * @return A redirect to the /cart GET endpoint, following the Post-Redirect-Get (PRG) pattern,
     *         to display the updated cart.
     */
    @PostMapping("/update")
    public String updateCart(@ModelAttribute CartUpdateRequest request, HttpSession session) {
        // Only proceed if an item ID is provided in the request.
        if (request.getItemId() != null) {
            // Delegate cart update logic to the CartService.
            cartService.updateCart(session, request.getItemId(), request.getUpdateMethod(), request.getQuantity());
        }
        // Redirect to the viewCart endpoint to display the updated cart.
        return "redirect:/cart";
    }
}
