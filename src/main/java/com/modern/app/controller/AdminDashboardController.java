package com.modern.app.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {

    @GetMapping("/dashboard")
    public String viewAdminDashboard(HttpSession session, Model model) {
        // Check for session and user authentication
        if (session == null || session.getAttribute("user") == null) {
            // In a real application, this would likely be handled by Spring Security
            // or an interceptor, possibly redirecting to a login page or an error page.
            return "redirect:/unauthorized"; // Redirect to a common unauthorized path
        }

        String role = (String) session.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            model.addAttribute("authError", "Access Denied: Administrative privileges required.");
            // Returns a view specifically for unauthorized access within the admin context
            return "admin/unauthorized"; // Assuming a template like templates/admin/unauthorized.html
        }

        // Mock administrative stats
        model.addAttribute("totalUsers", 583);
        model.addAttribute("totalSales", "$14,582.00");
        model.addAttribute("pendingShipments", 12);

        // Returns the name of the view template (e.g., src/main/resources/templates/admin/dashboard.html)
        return "admin/dashboard";
    }

    // A placeholder for an unauthorized page, if redirecting to /unauthorized
    // In a real app, you'd likely have a dedicated controller for common error pages.
    @GetMapping("/unauthorized")
    public String unauthorized(Model model) {
        model.addAttribute("authError", "You are not authorized to view this page.");
        return "error/unauthorized"; // Or a generic error page
    }
}