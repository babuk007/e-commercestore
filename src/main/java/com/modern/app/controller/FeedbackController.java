package com.modern.app.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Assuming these DTOs are defined in com.modern.app.dto package
// For the purpose of this single file output, their definitions are inline for completeness.
// In a real application, they would be in their own respective files.

/**
 * DTO representing the feedback request payload.
 * This replaces the Struts ActionForm.
 */
class FeedbackRequest {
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

/**
 * DTO representing the feedback response payload.
 * This carries the confirmation messages back to the client.
 */
class FeedbackResponse {
    private String confirmedSender;
    private String message;

    public FeedbackResponse(String confirmedSender, String message) {
        this.confirmedSender = confirmedSender;
        this.message = message;
    }

    public String getConfirmedSender() {
        return confirmedSender;
    }

    public String getMessage() {
        return message;
    }
}

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    private static final Logger log = LoggerFactory.getLogger(FeedbackController.class);

    @PostMapping
    public ResponseEntity<FeedbackResponse> submitFeedback(@RequestBody FeedbackRequest feedbackRequest) {
        String senderName = feedbackRequest.getSenderName();
        String comments = feedbackRequest.getComments();
        int rating = feedbackRequest.getRating();

        log.info("New customer feedback received from: {}", senderName);
        log.info("Rating: {} / 5. Comments: {}", rating, comments);

        // Simulation of storing review (original business logic retained)
        // In a real-world application, this would typically involve calling a service layer
        // For example: feedbackService.saveFeedback(feedbackRequest);

        FeedbackResponse response = new FeedbackResponse(
            senderName,
            "Thank you for rating our modern Spring Boot storefront."
        );

        // Returns HTTP 200 OK with the feedback response object as JSON
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
