package com.modern.app.controller;

import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/order-history")
public class OrderHistoryController {

    @GetMapping
    public ResponseEntity<List<String>> getOrderHistory(HttpSession session) {
        if (session == null || session.getAttribute("user") == null) {
            // In a real application, this would typically be handled by Spring Security
            // returning a 401 Unauthorized status, potentially with more details.
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }

        String user = (String) session.getAttribute("user");
        System.out.println("Fetching order history from modern service for user: " + user);

        List<String> mockOrders = new ArrayList<>();
        mockOrders.add("ORD-582928 (Date: 05/12/2026, Status: DELIVERED, Total: $149.50)");
        mockOrders.add("ORD-928401 (Date: 06/18/2026, Status: SHIPPED, Total: $29.99)");

        return new ResponseEntity<>(mockOrders, HttpStatus.OK);
    }
}