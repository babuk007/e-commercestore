package com.modern.app.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    private static final Logger log = LoggerFactory.getLogger(FeedbackController.class);

    @PostMapping
    public ResponseEntity<FeedbackResponse> submitFeedback(@Valid @RequestBody FeedbackRequest feedbackRequest) {
        String senderName = feedbackRequest.getSenderName();
        String comments = feedbackRequest.getComments();
        int rating = feedbackRequest.getRating();

        log.info("New customer feedback received from: {}", senderName);
        log.info("Rating: {} / 5. Comments: {}", rating, comments);

        // Simulation of storing review (e.g., calling a service layer here)

        FeedbackResponse response = new FeedbackResponse(
            senderName,
            "Thank you for rating our modern Spring Boot application."
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Inner DTOs to keep all code in a single file as per request constraints.
    // In a real-world application, these would typically be in a separate 'dto' package.

    @Data
    public static class FeedbackRequest {
        @NotBlank(message = "Sender name cannot be empty")
        private String senderName;

        @NotBlank(message = "Comments cannot be empty")
        private String comments;

        @Min(value = 1, message = "Rating must be at least 1")
        @Max(value = 5, message = "Rating must be at most 5")
        private int rating;
    }

    @Data
    @AllArgsConstructor
    public static class FeedbackResponse {
        private String confirmedSender;
        private String feedbackMessage;
    }
}
