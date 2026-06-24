package com.legacy.app.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {

    @GetMapping("/dashboard")
    public String viewAdminDashboard(HttpServletRequest request, Model model) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            // User not logged in, redirect to login page
            return "redirect:/login";
        }

        String role = (String) session.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            // User is logged in but does not have ADMIN role
            model.addAttribute("authError", "Access Denied: Administrative privileges required.");
            return "error/access-denied"; // Assumes a Thymeleaf template: src/main/resources/templates/error/access-denied.html
        }

        // Mock administrative stats
        model.addAttribute("totalUsers", 583);
        model.addAttribute("totalSales", "$14,582.00");
        model.addAttribute("pendingShipments", 12);

        // Return the name of the view template (e.g., src/main/resources/templates/admin/dashboard.html)
        return "admin/dashboard";
    }
}