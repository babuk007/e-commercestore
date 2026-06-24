package com.modern.app.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/order")
public class OrderHistoryController {

    private static final Logger logger = LoggerFactory.getLogger(OrderHistoryController.class);

    @GetMapping("/history")
    public String getOrderHistory(HttpSession session, Model model) {

        // Original session check logic
        if (session == null || session.getAttribute("user") == null) {
            logger.warn("User session is invalid or user not logged in. Redirecting to error.");
            return "error"; // Assuming an 'error.html' or similar view exists
        }

        String user = (String) session.getAttribute("user");
        logger.info("Fetching order history for user: {}", user);

        // Original business logic for mock orders
        List<String> mockOrders = new ArrayList<>();
        mockOrders.add("ORD-582928 (Date: 05/12/2026, Status: DELIVERED, Total: $149.50)");
        mockOrders.add("ORD-928401 (Date: 06/18/2026, Status: SHIPPED, Total: $29.99)");

        // Add data to the model for the view
        model.addAttribute("orders", mockOrders);

        // Return the name of the view template (e.g., 'orderHistory.html')
        return "orderHistory"; // Assuming an 'orderHistory.html' or similar view exists
    }
}