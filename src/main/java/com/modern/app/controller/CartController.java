package com.modern.app.controller;

import com.modern.app.form.CartUpdateForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.HashMap;
import java.util.Map;

/**
 * Modernized Spring Boot Controller equivalent to the legacy Struts CartAction.
 * Manages shopping cart operations using session attributes.
 */
@Controller
@RequestMapping("/cart") // Base path for cart-related operations
@SessionAttributes("cart") // Tells Spring to store the "cart" model attribute in the session
public class CartController {

    /**
     * This method is called to create the "cart" model attribute if it's not already in the session.
     * It mimics the original Struts behavior of initializing the cart if it's null in the session.
     * Spring manages its lifecycle due to @SessionAttributes annotation on the class.
     */
    @ModelAttribute("cart")
    public Map<String, Integer> setUpCart() {
        return new HashMap<>();
    }

    /**
     * Handles the update logic for the shopping cart.
     * This method corresponds to the `execute` method in the original Struts Action,
     * typically invoked via a form submission (POST request).
     *
     * @param cart      The shopping cart, retrieved from the session by Spring.
     * @param cartForm  The form containing item ID, update method, and quantity, bound from request parameters.
     * @param model     The model to pass attributes to the view.
     * @return The name of the view to render (e.g., "view.html").
     */
    @PostMapping("/update")
    public String updateCart(
            @ModelAttribute("cart") Map<String, Integer> cart, // Injects/retrieves cart from session
            @ModelAttribute CartUpdateForm cartForm,           // Binds form data to POJO
            Model model) {

        // Original logic: if (cartForm != null && cartForm.getItemId() != null)
        // With @ModelAttribute, cartForm will always be non-null. Check itemId.
        if (cartForm.getItemId() != null) {
            String itemId = cartForm.getItemId();
            String method = cartForm.getUpdateMethod();
            int qty = cartForm.getQuantity();

            if ("add".equals(method)) {
                // Using Java 8+ Map.getOrDefault for cleaner access
                int currentQty = cart.getOrDefault(itemId, 0);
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

        // The original Struts action returned mapping.findForward("view").
        // In Spring MVC, returning a String like "view" resolves to a view template named "view".
        // Adding cart to model ensures it's readily available for display in the view.
        model.addAttribute("cartItems", cart);
        return "view";
    }

    /**
     * Provides an explicit GET endpoint to display the current content of the shopping cart.
     * This method is commonly paired with the "view" forward from the update method.
     *
     * @param cart  The shopping cart, retrieved from the session by Spring.
     * @param model The model to pass attributes to the view.
     * @return The name of the view to render (e.g., "view.html").
     */
    @GetMapping("/view")
    public String viewCart(@ModelAttribute("cart") Map<String, Integer> cart, Model model) {
        model.addAttribute("cartItems", cart); // Add cart to model for display in the view
        return "view"; // Resolves to the 'view' template
    }
}

// --- Supporting POJO for form data ---
// File: src/main/java/com/modern/app/form/CartUpdateForm.java
package com.modern.app.form;

/**
 * POJO representing the form data for cart updates.
 * This replaces the legacy Struts CartForm.
 */
public class CartUpdateForm {
    private String itemId;
    private String updateMethod; // e.g., "add", "remove", "update"
    private int quantity;        // Only relevant for "add" or "update"

    // Default constructor is usually required for @ModelAttribute binding
    public CartUpdateForm() {
    }

    // Getters and Setters

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getUpdateMethod() {
        return updateMethod;
    }

    public void setUpdateMethod(String updateMethod) {
        this.updateMethod = updateMethod;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
