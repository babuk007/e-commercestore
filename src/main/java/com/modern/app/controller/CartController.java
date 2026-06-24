package com.modern.app.controller;

import com.modern.app.service.CartService;
import com.modern.app.dto.CartRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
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
@SessionAttributes("cart") // Declares "cart" as a session-scoped model attribute
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    /**
     * Initializes the 'cart' Map in the session if it doesn't already exist.
     * This method is called by Spring MVC before any @RequestMapping method
     * if the "cart" attribute is not present in the session.
     * It mimics the legacy 'if (cart == null) { cart = new HashMap<>(); session.setAttribute("cart", cart); }' logic.
     *
     * @return An empty HashMap representing the shopping cart.
     */
    @ModelAttribute("cart")
    public Map<String, Integer> initializeCart() {
        return new HashMap<>();
    }

    /**
     * Handles the display of the shopping cart.
     * This corresponds to the 'mapping.findForward("view")' logic in the legacy Struts action,
     * showing the current state of the cart after any updates.
     *
     * @param cart The shopping cart retrieved from the session.
     * @return The logical view name to render the cart page.
     */
    @GetMapping
    public String viewCart(@SessionAttribute("cart") Map<String, Integer> cart) {
        // The 'cart' is available to the view, potentially via Thymeleaf's session scope
        // or if explicitly added to the model by Spring via @SessionAttributes.
        return "cartView"; // Renders src/main/resources/templates/cartView.html (or similar)
    }

    /**
     * Processes updates to the shopping cart, such as adding, removing, or updating item quantities.
     * This method directly replaces the core business logic within the legacy Struts 'execute' method.
     *
     * @param cartRequest The DTO containing item ID, update method, and quantity, bound from the form submission.
     * @param cart        The shopping cart Map, automatically retrieved from the session.
     * @return A redirect to the '/cart' GET endpoint to display the updated cart (Post/Redirect/Get pattern).
     */
    @PostMapping("/update")
    public String updateCart(@ModelAttribute CartRequest cartRequest,
                             @SessionAttribute("cart") Map<String, Integer> cart) {
        
        // The original Struts action had a check for cartForm != null and itemId != null.
        // With @ModelAttribute, cartRequest will be created. We should still check itemId.
        if (cartRequest != null && cartRequest.getItemId() != null) {
            cartService.processCartUpdate(cart, cartRequest.getItemId(),
                                            cartRequest.getUpdateMethod(), cartRequest.getQuantity());
        }
        
        return "redirect:/cart"; // Redirect to the cart view page after update
    }
}
