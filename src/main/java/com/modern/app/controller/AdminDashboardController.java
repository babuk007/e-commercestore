package com.modern.app.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminDashboardController {

    @GetMapping("/admin/dashboard")
    public String getAdminDashboard(HttpSession session, HttpServletRequest request, Model model) {
        // Check if session exists and user is logged in (equivalent to Struts session check)
        if (session == null || session.getAttribute("user") == null) {
            // In a real application, you might redirect to a login page or an access denied page.
            // For direct translation, we return a view named "unauthorized".
            return "unauthorized";
        }

        String role = (String) session.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            model.addAttribute("authError", "Access Denied: Administrative privileges required.");
            return "unauthorized"; // Returns a view named "unauthorized"
        }

        // Mock administrative stats - equivalent to request.setAttribute
        model.addAttribute("totalUsers", 583);
        model.addAttribute("totalSales", "$14,582.00");
        model.addAttribute("pendingShipments", 12);

        return "dashboard"; // Returns a view named "dashboard"
    }
}
