package com.legacy.app.action;

import java.util.Map;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

public class CheckoutAction extends Action {
    @Override
    @SuppressWarnings("unchecked")
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            request.setAttribute("checkoutError", "You must login to complete checkout.");
            return mapping.findForward("failure");
        }

        Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            request.setAttribute("checkoutError", "Your shopping cart is currently empty.");
            return mapping.findForward("failure");
        }

        System.out.println("Processing payment & legacy fulfillment for user: " + session.getAttribute("user"));
        
        // Successful purchase - clear cart and record order
        session.removeAttribute("cart");
        request.setAttribute("orderStatus", "SUCCESS");
        request.setAttribute("orderNumber", "ORD-" + System.currentTimeMillis() % 1000000);

        return mapping.findForward("success");
    }
}
