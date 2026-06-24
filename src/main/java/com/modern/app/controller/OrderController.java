package com.modern.app.controller;

import com.modern.app.service.OrderService;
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
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/history")
    public String getOrderHistory(HttpSession session, Model model) {
        // Original legacy session check for user authentication is preserved.
        // In a full modernization, Spring Security would typically handle this.
        if (session == null || session.getAttribute("user") == null) {
            // Returns the logical view name for the error page (e.g., error.html)
            return "error"; 
        }

        String user = (String) session.getAttribute("user");
        
        // Delegate business logic to the service layer for fetching orders.
        // The logging from legacy code is now handled within the service.
        List<String> orders = orderService.getUserOrderHistory(user);

        // Add the retrieved orders to the Model, making them accessible to the view template.
        model.addAttribute("orders", orders);

        // Returns the logical view name for the order history page (e.g., orderHistory.html)
        return "orderHistory";
    }
}
