package com.modern.app.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {

    @GetMapping("/dashboard")
    public String getAdminDashboard(HttpSession session, HttpServletRequest request, Model model) {
        // Check if session exists and user is logged in
        if (session == null || session.getAttribute("user") == null) {
            // In a real application, Spring Security would typically handle authentication
            // and redirect to a login page or specific access denied page.
            // For direct modernization, we return the 'unauthorized' view as per original Struts logic.
            return "unauthorized"; // Assumes an 'unauthorized.html' template
        }

        String role = (String) session.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            // Access Denied: Administrative privileges required.
            model.addAttribute("authError", "Access Denied: Administrative privileges required.");
            return "unauthorized"; // Assumes an 'unauthorized.html' template
        }

        // Mock administrative stats - data for the view
        model.addAttribute("totalUsers", 583);
        model.addAttribute("totalSales", "$14,582.00");
        model.addAttribute("pendingShipments", 12);

        return "dashboard"; // Assumes a 'dashboard.html' template
    }
}