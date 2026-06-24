package com.modern.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.HttpSession;

@Controller
public class AdminDashboardController {

    @GetMapping("/admin/dashboard")
    public String dashboard(HttpSession session, Model model) {
        // Authentication check: No session or no user in session
        // In a real application, this would typically be handled by Spring Security.
        if (session == null || session.getAttribute("user") == null) {
            // Redirect to a login page if the user is not authenticated
            return "redirect:/login"; // Assuming a '/login' endpoint exists
        }

        // Authorization check: User must have ADMIN role
        // In a real application, this would typically be handled by Spring Security's @PreAuthorize or authorization filters.
        String role = (String) session.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            model.addAttribute("authError", "Access Denied: Administrative privileges required.");
            // Return an access denied view if the user is not authorized
            return "access-denied"; // Assuming an 'access-denied.html' template
        }

        // Mock administrative stats (business logic preserved)
        model.addAttribute("totalUsers", 583);
        model.addAttribute("totalSales", "$14,582.00");
        model.addAttribute("pendingShipments", 12);

        // Return the name of the view template (e.g., admin-dashboard.html)
        return "admin-dashboard"; // Assuming an 'admin-dashboard.html' template
    }
}
