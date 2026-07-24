package com.legacy.app.action;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

public class AdminDashboardAction extends Action {
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            return mapping.findForward("unauthorized");
        }

        String role = (String) session.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            request.setAttribute("authError", "Access Denied: Administrative privileges required.");
            return mapping.findForward("unauthorized");
        }

        // Mock administrative stats
        request.setAttribute("totalUsers", 583);
        request.setAttribute("totalSales", "$14,582.00");
        request.setAttribute("pendingShipments", 12);

        return mapping.findForward("dashboard");
    }
}
