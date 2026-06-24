package com.modern.app.controller;

import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/order-history")
public class OrderHistoryController {

    @GetMapping
    public String getOrderHistory(HttpSession session, Model model) {
        // Original session check for authentication
        if (session == null || session.getAttribute("user") == null) {
            // In a real application, this would typically redirect to a login page
            // or a dedicated error handling view/controller.
            return "error"; // Assumes an 'error.html' or similar view exists
        }

        String user = (String) session.getAttribute("user");
        System.out.println("Fetching order history from modern service for user: " + user);

        // Original business logic retained: mock order data
        List<String> mockOrders = new ArrayList<>();
        mockOrders.add("ORD-582928 (Date: 05/12/2026, Status: DELIVERED, Total: $149.50)");
        mockOrders.add("ORD-928401 (Date: 06/18/2026, Status: SHIPPED, Total: $29.99)");

        // Passing data to the view using Spring's Model
        model.addAttribute("orders", mockOrders);
        
        return "orderHistory"; // Assumes an 'orderHistory.html' or similar view exists
    }
}