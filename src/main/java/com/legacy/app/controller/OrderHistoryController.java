package com.legacy.app.controller;

import com.legacy.app.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import java.util.List;

@Controller
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderHistoryController {

    private static final Logger logger = LoggerFactory.getLogger(OrderHistoryController.class);

    private final OrderService orderService;

    @GetMapping("/history")
    public String getOrderHistory(HttpServletRequest request, Model model, RedirectAttributes redirectAttributes) {
        HttpSession session = request.getSession(false); // Get existing session, don't create new
        String user = null;
        if (session != null) {
            user = (String) session.getAttribute("user");
        }

        if (user == null) {
            logger.warn("Attempted to access order history without a logged-in user.");
            redirectAttributes.addFlashAttribute("errorMessage", "You must be logged in to view order history.");
            return "redirect:/login"; // Redirect to a login page or error handler
        }

        logger.info("Fetching order history from modern service for user: {}", user);

        List<String> orders = orderService.getUserOrders(user);
        model.addAttribute("orders", orders);

        return "orderHistoryView"; // This would resolve to a template like src/main/resources/templates/orderHistoryView.html
    }
}
