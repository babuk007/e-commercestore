package com.legacy.app.action;

import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

public class OrderHistoryAction extends Action {
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            return mapping.findForward("error");
        }

        String user = (String) session.getAttribute("user");
        System.out.println("Fetching order history from legacy DB for user: " + user);

        List<String> mockOrders = new ArrayList<String>();
        mockOrders.add("ORD-582928 (Date: 05/12/2026, Status: DELIVERED, Total: $149.50)");
        mockOrders.add("ORD-928401 (Date: 06/18/2026, Status: SHIPPED, Total: $29.99)");

        request.setAttribute("orders", mockOrders);
        return mapping.findForward("success");
    }
}
