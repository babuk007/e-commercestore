package com.legacy.app.action;

import java.util.HashMap;
import java.util.Map;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import com.legacy.app.form.CartForm;

public class CartAction extends Action {
    @Override
    @SuppressWarnings("unchecked")
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        HttpSession session = request.getSession(true);
        Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");
        if (cart == null) {
            cart = new HashMap<String, Integer>();
            session.setAttribute("cart", cart);
        }

        CartForm cartForm = (CartForm) form;
        if (cartForm != null && cartForm.getItemId() != null) {
            String itemId = cartForm.getItemId();
            String method = cartForm.getUpdateMethod();
            int qty = cartForm.getQuantity();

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

        return mapping.findForward("view");
    }
}
