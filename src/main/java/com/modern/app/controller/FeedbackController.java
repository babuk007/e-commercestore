package com.modern.app.controller;

import com.modern.app.dto.FeedbackForm; // Assuming FeedbackForm is defined in a DTO package
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Controller // Marks this class as a Spring MVC controller
public class FeedbackController {

    private static final Logger log = LoggerFactory.getLogger(FeedbackController.class);

    /**
     * Handles GET requests to display the feedback form.
     * Initializes an empty FeedbackForm object and adds it to the model.
     * This allows Thymeleaf or other templating engines to bind form fields.
     * @param model The Spring Model to pass data to the view.
     * @return The logical view name ("feedback-form").
     */
    @GetMapping("/feedback")
    public String showFeedbackForm(Model model) {
        model.addAttribute("feedbackForm", new FeedbackForm());
        return "feedback-form"; // Assumes a template like src/main/resources/templates/feedback-form.html
    }

    /**
     * Handles POST requests for feedback submission.
     * Binds form data from the request to a FeedbackForm object using @ModelAttribute.
     * Processes the feedback and adds confirmation messages to the model.
     * @param feedbackForm The DTO containing submitted feedback data.
     * @param model The Spring Model to pass data to the view.
     * @return The logical view name ("feedback-success") to display confirmation.
     */
    @PostMapping("/feedback")
    public String processFeedback(@ModelAttribute FeedbackForm feedbackForm, Model model) {
        String senderName = feedbackForm.getSenderName();
        String comments = feedbackForm.getComments();
        int rating = feedbackForm.getRating();

        // Logging the feedback, replacing System.out.println
        log.info("New customer feedback received from: {}", senderName);
        log.info("Rating: {} / 5. Comments: {}", rating, comments);

        // Simulation of storing review - this is where business logic would reside.
        // In a real application, a service layer would be invoked here, e.g.,
        // feedbackService.saveFeedback(feedbackForm);

        // Adding attributes to the model, similar to request.setAttribute in Struts
        model.addAttribute("confirmedSender", senderName);
        model.addAttribute("feedbackReceived", "Thank you for rating our storefront.");

        return "feedback-success"; // Assumes a template like src/main/resources/templates/feedback-success.html
    }
}

// NOTE: The FeedbackForm DTO would be in a separate file:
// src/main/java/com/modern/app/dto/FeedbackForm.java
/*
package com.modern.app.dto;

public class FeedbackForm {
    private String senderName;
    private String comments;
    private int rating;

    public String getSenderName() {
        return senderName;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }
}
*/