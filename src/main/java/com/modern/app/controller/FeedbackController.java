package com.modern.app.controller;

import com.modern.app.dto.FeedbackRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FeedbackController {

    private static final Logger logger = LoggerFactory.getLogger(FeedbackController.class);

    @PostMapping("/feedback")
    public String processFeedback(@ModelAttribute FeedbackRequest feedbackRequest, Model model) {

        String senderName = feedbackRequest.getSenderName();
        String comments = feedbackRequest.getComments();
        int rating = feedbackRequest.getRating();

        logger.info("New customer feedback received from: {}", senderName);
        logger.info("Rating: {} / 5. Comments: {}", rating, comments);

        // Simulation of storing review (e.g., calling a service layer)
        model.addAttribute("confirmedSender", senderName);
        model.addAttribute("feedbackReceived", "Thank you for rating our modern storefront.");

        // In a real application, you might redirect or return a specific view
        return "success"; // This will resolve to src/main/resources/templates/success.html
    }
}
