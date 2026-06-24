package com.modern.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {

    @GetMapping("/dashboard")
    public String getAdminDashboard(HttpSession session, Model model) {
        // Check if user is logged in
        if (session == null || session.getAttribute("user") == null) {
            // User is not authenticated. Forward to unauthorized view.
            return "unauthorized"; // Assumes an unauthorized.html template exists
        }

        // Check user role for authorization
        String role = (String) session.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            model.addAttribute("authError", "Access Denied: Administrative privileges required.");
            // User is authenticated but not authorized. Forward to unauthorized view.
            return "unauthorized"; // Assumes an unauthorized.html template exists
        }

        // Mock administrative stats
        model.addAttribute("totalUsers", 583);
        model.addAttribute("totalSales", "$14,582.00");
        model.addAttribute("pendingShipments", 12);

        // Return the name of the view template (e.g., dashboard.html)
        return "dashboard";
    }
}
