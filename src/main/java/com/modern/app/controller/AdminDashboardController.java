package com.modern.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import javax.servlet.http.HttpSession;

@Controller
public class AdminDashboardController {

    @GetMapping("/admin/dashboard")
    public String viewAdminDashboard(HttpSession session, Model model) {
        // Check for authenticated user
        if (session == null || session.getAttribute("user") == null) {
            return "unauthorized"; // Redirects to an unauthorized view
        }

        // Check for administrative role
        String role = (String) session.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            model.addAttribute("authError", "Access Denied: Administrative privileges required.");
            return "unauthorized"; // Redirects to an unauthorized view with an error message
        }

        // Mock administrative stats - equivalent to request.setAttribute
        model.addAttribute("totalUsers", 583);
        model.addAttribute("totalSales", "$14,582.00");
        model.addAttribute("pendingShipments", 12);

        return "dashboard"; // Returns the view name for the admin dashboard
    }
}