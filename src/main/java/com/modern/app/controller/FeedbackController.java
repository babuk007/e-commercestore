package com.modern.app.controller;

import com.modern.app.form.FeedbackForm;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Modernized Spring Boot Controller for handling feedback submissions.
 * Replaces the legacy Struts FeedbackAction.
 */
@Controller
@RequestMapping("/feedback") // Base path for all feedback related operations
@Slf4j // Using Lombok's @Slf4j for logging
public class FeedbackController {

    /**
     * Displays the feedback form.
     * This method would typically serve an HTML template containing the form.
     *
     * @param model The Spring Model to pass data to the view.
     * @return The name of the view template (e.g., "feedbackForm.html").
     */
    @GetMapping
    public String showFeedbackForm(Model model) {
        // Provide an empty form object for the template to bind to
        model.addAttribute("feedbackForm", new FeedbackForm());
        return "feedbackForm"; // Assumes a feedbackForm.html template exists
    }

    /**
     * Processes the submitted feedback form.
     * Replaces the execute method of the Struts Action.
     *
     * @param feedbackForm The form data bound from the request parameters.
     * @param model        The Spring Model to pass data to the view.
     * @return The name of the success view template (e.g., "success.html").
     */
    @PostMapping
    public String submitFeedback(@ModelAttribute FeedbackForm feedbackForm, Model model) {
        String senderName = feedbackForm.getSenderName();
        String comments = feedbackForm.getComments();
        int rating = feedbackForm.getRating();

        // Logging feedback details using SLF4J
        log.info("New customer feedback received from: {}", senderName);
        log.info("Rating: {} / 5. Comments: {}", rating, comments);

        // Simulate storing review or further business logic
        // In a real application, this would involve calling a service layer
        // e.g., feedbackService.saveFeedback(feedbackForm);

        // Add attributes to the model to be displayed on the success page
        model.addAttribute("confirmedSender", senderName);
        model.addAttribute("feedbackReceived", "Thank you for rating our modern storefront.");

        return "success"; // Assumes a success.html template exists
    }
}

// Supporting file: src/main/java/com/modern/app/form/FeedbackForm.java
// package com.modern.app.form;
// import lombok.Data;
// @Data // Lombok annotation to generate getters, setters, equals, hashCode, toString
// public class FeedbackForm {
//     private String senderName;
//     private String comments;
//     private int rating;
// }
