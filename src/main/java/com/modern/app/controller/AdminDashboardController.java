package com.modern.app.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminDashboardController {

    @GetMapping("/admin/dashboard")
    public String showAdminDashboard(HttpSession session, HttpServletRequest request, Model model) {
        // Original session validation logic
        if (session == null || session.getAttribute("user") == null) {
            // In a real application, this would often be handled by Spring Security
            // or a dedicated authentication filter/interceptor.
            return "unauthorized"; // Assuming an 'unauthorized.html' or similar view
        }

        // Original role check logic
        String role = (String) session.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            model.addAttribute("authError", "Access Denied: Administrative privileges required.");
            return "unauthorized"; // Assuming an 'unauthorized.html' or similar view
        }

        // Mock administrative stats - migrated from request.setAttribute to Model.addAttribute
        model.addAttribute("totalUsers", 583);
        model.addAttribute("totalSales", "$14,582.00");
        model.addAttribute("pendingShipments", 12);

        return "admin/dashboard"; // Assuming an 'admin/dashboard.html' or similar view
    }
}
