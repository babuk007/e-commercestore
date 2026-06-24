package com.modern.app.controller;

import com.modern.app.dto.CartRequest;
import com.modern.app.model.Cart;
import com.modern.app.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cart")
@RequiredArgsConstructor
@SessionAttributes("cart")
public class CartController {

    private final CartService cartService;

    /**
     * Initializes the cart if it's not already in the session. This method is called
     * before any @RequestMapping methods if a 'cart' attribute is not found in the session.
     * @return A new Cart instance.
     */
    @ModelAttribute("cart")
    public Cart initializeCart() {
        return new Cart();
    }

    /**
     * Displays the current items in the shopping cart.
     * @param cart The cart object retrieved from the session (or newly initialized).
     * @param model The Spring Model for passing data to the view.
     * @return The name of the view template (e.g., "cartView").
     */
    @GetMapping
    public String viewCart(@ModelAttribute("cart") Cart cart, Model model) {
        model.addAttribute("cartItems", cart.getItems());
        // Provide an empty CartRequest object for the form on the view page
        model.addAttribute("cartRequest", new CartRequest()); 
        return "cartView"; // This corresponds to Struts' mapping.findForward("view")
    }

    /**
     * Handles updates to the shopping cart (add, remove, update item quantity).
     * @param cartRequest DTO containing item details and update method from the form.
     * @param cart The cart object retrieved from the session.
     * @param redirectAttributes Used for passing messages after a redirect.
     * @return A redirect to the cart view page.
     */
    @PostMapping("/update")
    public String updateCart(@ModelAttribute CartRequest cartRequest,
                             @ModelAttribute("cart") Cart cart,
                             RedirectAttributes redirectAttributes) {

        // Emulating the original Struts action's check for itemId presence
        if (cartRequest.getItemId() != null && !cartRequest.getItemId().trim().isEmpty()) {
            cartService.updateCart(
                cart,
                cartRequest.getItemId(),
                cartRequest.getUpdateMethod(),
                cartRequest.getQuantity()
            );
            redirectAttributes.addFlashAttribute("message", "Cart updated successfully!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Item ID cannot be empty.");
        }

        return "redirect:/cart"; // Redirects to the @GetMapping("/cart") method
    }
}
