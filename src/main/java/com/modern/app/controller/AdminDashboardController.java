package com.modern.app.controller;

import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminDashboardController {

    @GetMapping("/admin/dashboard")
    public String viewAdminDashboard(HttpSession session, Model model) {
        // Session check similar to legacy Struts
        if (session == null || session.getAttribute("user") == null) {
            return "unauthorized"; // Returns unauthorized view
        }

        String role = (String) session.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            model.addAttribute("authError", "Access Denied: Administrative privileges required.");
            return "unauthorized"; // Returns unauthorized view
        }

        // Mock administrative stats, added to Spring's Model
        model.addAttribute("totalUsers", 583);
        model.addAttribute("totalSales", "$14,582.00");
        model.addAttribute("pendingShipments", 12);

        return "dashboard"; // Returns dashboard view
    }
}