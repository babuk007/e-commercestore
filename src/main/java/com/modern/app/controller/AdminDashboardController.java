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
        // Original session check for user presence
        if (session == null || session.getAttribute("user") == null) {
            // In a real application, this might redirect to a login page
            return "unauthorized"; // Returns a view named 'unauthorized'
        }

        // Original role-based authorization check
        String role = (String) session.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            model.addAttribute("authError", "Access Denied: Administrative privileges required.");
            return "unauthorized"; // Returns a view named 'unauthorized'
        }

        // Mock administrative stats, adapted to Spring Model
        model.addAttribute("totalUsers", 583);
        model.addAttribute("totalSales", "$14,582.00");
        model.addAttribute("pendingShipments", 12);

        return "dashboard"; // Returns a view named 'dashboard'
    }
}