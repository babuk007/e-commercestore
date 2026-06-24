package com.modern.app.controller;

import lombok.RequiredArgsConstructor;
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
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderHistoryController {

    private static final Logger log = LoggerFactory.getLogger(OrderHistoryController.class);

    @GetMapping("/history")
    public String getOrderHistory(HttpSession session, Model model) {
        // Original Struts login/session check logic
        if (session == null || session.getAttribute("user") == null) {
            log.warn("Unauthorized access attempt to order history. User session not found or user not logged in.");
            // In Spring Boot, this would typically redirect to a login page
            return "redirect:/login"; 
        }

        String user = (String) session.getAttribute("user");
        log.info("Fetching order history for user: {}", user);

        // Original business logic: fetching mock orders
        // In a real application, this logic would be delegated to a @Service layer
        List<String> mockOrders = new ArrayList<>();
        mockOrders.add("ORD-582928 (Date: 05/12/2026, Status: DELIVERED, Total: $149.50)");
        mockOrders.add("ORD-928401 (Date: 06/18/2026, Status: SHIPPED, Total: $29.99)");

        // Struts request.setAttribute is replaced by Spring Model.addAttribute
        model.addAttribute("orders", mockOrders);
        
        // Struts mapping.findForward("success") is replaced by returning the view name
        // This will typically resolve to src/main/resources/templates/orderHistory.html
        return "orderHistory";
    }
}