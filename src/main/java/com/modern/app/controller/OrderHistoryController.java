package com.modern.app.controller;

import com.modern.app.service.OrderHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderHistoryController {

    private final OrderHistoryService orderHistoryService;

    @GetMapping("/history")
    public String getOrderHistory(HttpSession session, Model model) {
        // Original session check for user authentication
        if (session.getAttribute("user") == null) {
            // In a real application, this would redirect to a login page or specific error view
            return "redirect:/error"; // Assuming an /error endpoint or view exists
        }

        String username = (String) session.getAttribute("user");
        System.out.println("Fetching order history for user: " + username);

        List<String> orders = orderHistoryService.getOrdersForUser(username);

        model.addAttribute("orders", orders); // Data for the view (e.g., Thymeleaf template)
        return "orderHistory"; // Logical view name, resolves to src/main/resources/templates/orderHistory.html
    }
}

// --- Additional modernized file (OrderHistoryService.java) ---
// package com.modern.app.service;
// 
// import org.springframework.stereotype.Service;
// import java.util.ArrayList;
// import java.util.List;
// 
// @Service
// public class OrderHistoryService {
// 
//     public List<String> getOrdersForUser(String username) {
//         // Mimicking legacy data fetching/generation
//         List<String> mockOrders = new ArrayList<>();
//         mockOrders.add("ORD-582928 (Date: 05/12/2026, Status: DELIVERED, Total: $149.50)");
//         mockOrders.add("ORD-928401 (Date: 06/18/2026, Status: SHIPPED, Total: $29.99)");
//         System.out.println("Order history retrieved from service for user: " + username);
//         return mockOrders;
//     }
// }