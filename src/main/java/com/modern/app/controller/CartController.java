package com.modern.app.controller;

import com.modern.app.dto.CartUpdateDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/cart")
public class CartController {

    @SuppressWarnings("unchecked")
    private Map<String, Integer> getCartFromSession(HttpSession session) {
        Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");
        if (cart == null) {
            cart = new HashMap<>();
            session.setAttribute("cart", cart);
        }
        return cart;
    }

    @GetMapping("/")
    public String viewCart(HttpSession session, Model model) {
        Map<String, Integer> cart = getCartFromSession(session);
        model.addAttribute("cartItems", cart);
        return "cartView"; // Assumes a view named cartView.html or cartView.jsp
    }

    @PostMapping("/")
    public String updateCart(@ModelAttribute CartUpdateDto cartUpdateDto, HttpSession session) {
        Map<String, Integer> cart = getCartFromSession(session);

        // Original business logic adapted from CartAction.execute
        if (cartUpdateDto != null && cartUpdateDto.getItemId() != null) {
            String itemId = cartUpdateDto.getItemId();
            String method = cartUpdateDto.getUpdateMethod();
            int qty = cartUpdateDto.getQuantity();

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
        return "redirect:/cart"; // Redirect to the GET /cart endpoint to refresh the view (PRG pattern)
    }
}
