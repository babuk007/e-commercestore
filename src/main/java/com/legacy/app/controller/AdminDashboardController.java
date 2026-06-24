package com.legacy.app.controller;

import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {

    @GetMapping("/dashboard")
    public String showAdminDashboard(HttpSession session, Model model) {
        // Original Struts session check translated
        if (session == null || session.getAttribute("user") == null) {
            return "unauthorized"; // Returns unauthorized view
        }

        String role = (String) session.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            model.addAttribute("authError", "Access Denied: Administrative privileges required.");
            return "unauthorized"; // Returns unauthorized view with error message
        }

        // Mock administrative stats (translated from request.setAttribute to Model.addAttribute)
        model.addAttribute("totalUsers", 583);
        model.addAttribute("totalSales", "$14,582.00");
        model.addAttribute("pendingShipments", 12);

        return "dashboard"; // Returns dashboard view
    }
}