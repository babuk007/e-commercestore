package com.modern.app.controller;

import com.modern.app.model.FeedbackRequest;
import com.modern.app.service.FeedbackService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/feedback")
@RequiredArgsConstructor
@Slf4j
public class FeedbackController {

    private final FeedbackService feedbackService;

    // Optional: A GET method to display the feedback form (assuming a form exists)
    // This mimics how a user might navigate to a form page before submission.
    @GetMapping
    public String showFeedbackForm(Model model) {
        // Initialize an empty form object for the view, typically used in Thymeleaf/JSP forms
        model.addAttribute("feedbackRequest", new FeedbackRequest("", "", 0));
        return "feedback-form"; // Renders a view named 'feedback-form'
    }

    @PostMapping("/submit")
    public String submitFeedback(@ModelAttribute FeedbackRequest feedbackRequest, Model model) {
        log.info("New customer feedback received from: {}", feedbackRequest.senderName());
        log.info("Rating: {} / 5. Comments: {}", feedbackRequest.rating(), feedbackRequest.comments());

        // Delegate the business logic (e.g., storing feedback) to the service layer
        feedbackService.processFeedback(feedbackRequest);

        // Add attributes to the model for the success view
        model.addAttribute("confirmedSender", feedbackRequest.senderName());
        model.addAttribute("feedbackReceived", "Thank you for rating our modern Spring Boot storefront.");

        return "feedback-success"; // Renders a view named 'feedback-success'
    }
}

// Supporting file: src/main/java/com/modern/app/model/FeedbackRequest.java
// package com.modern.app.model;
// public record FeedbackRequest(String senderName, String comments, int rating) {}

// Supporting file: src/main/java/com/modern/app/service/FeedbackService.java
// package com.modern.app.service;
// import com.modern.app.model.FeedbackRequest;
// import lombok.extern.slf4j.Slf4j;
// import org.springframework.stereotype.Service;
// @Service
// @Slf4j
// public class FeedbackService {
//     public void processFeedback(FeedbackRequest feedbackRequest) {
//         log.debug("Simulating storing feedback for: {}", feedbackRequest.senderName());
//         // In a real application, this would involve database operations, message queues, etc.
//     }
// }