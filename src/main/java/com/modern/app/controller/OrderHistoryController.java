package com.modern.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

@Controller
public class OrderHistoryController {

    @GetMapping("/order-history")
    public String getOrderHistory(HttpSession session, Model model) {
        // Check for user in session, similar to legacy Struts Action
        if (session == null || session.getAttribute("user") == null) {
            // In a real application, this would typically redirect to a login page or an access denied page.
            // For functional parity with mapping.findForward("error"), we return an "error" view name.
            return "error"; 
        }

        String user = (String) session.getAttribute("user");
        System.out.println("Fetching order history from modern service for user: " + user);

        // In a real application, this logic would be delegated to a @Service layer.
        // For this example, we keep the mock data generation inline for simplicity and direct translation.
        List<String> mockOrders = new ArrayList<>();
        mockOrders.add("ORD-582928 (Date: 05/12/2026, Status: DELIVERED, Total: $149.50)");
        mockOrders.add("ORD-928401 (Date: 06/18/2026, Status: SHIPPED, Total: $29.99)");

        // Add data to the Model to be accessible by the view (e.g., Thymeleaf template)
        model.addAttribute("orders", mockOrders);
        
        // Return the name of the view template (e.g., orderHistory.html or orderHistory.jsp)
        return "orderHistory"; 
    }
}