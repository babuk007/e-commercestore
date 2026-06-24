package com.modern.app.controller;

import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {

    @GetMapping("/dashboard")
    public String viewAdminDashboard(HttpSession session, Model model) {
        if (session == null || session.getAttribute("user") == null) {
            return "unauthorized"; // Or redirect to login page
        }

        String role = (String) session.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            model.addAttribute("authError", "Access Denied: Administrative privileges required.");
            return "unauthorized"; // Show an unauthorized view with error message
        }

        // Mock administrative stats
        model.addAttribute("totalUsers", 583);
        model.addAttribute("totalSales", "$14,582.00");
        model.addAttribute("pendingShipments", 12);

        return "dashboard"; // Assuming 'dashboard.html' or 'dashboard.jsp' exists
    }
}