package com.modern.app.controller;

import com.modern.app.dto.FeedbackRequest;
import com.modern.app.dto.FeedbackResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

        // Simulation of storing review (e.g., calling a service layer)
        // feedbackService.saveFeedback(feedbackRequest);

        FeedbackResponse response = new FeedbackResponse(
                senderName,
                "Thank you for rating our storefront. Your feedback has been received."
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

// src/main/java/com/modern/app/dto/FeedbackRequest.java
package com.modern.app.dto;

public class FeedbackRequest {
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

// src/main/java/com/modern/app/dto/FeedbackResponse.java
package com.modern.app.dto;

public class FeedbackResponse {
    private String confirmedSender;
    private String message;

    public FeedbackResponse(String confirmedSender, String message) {
        this.confirmedSender = confirmedSender;
        this.message = message;
    }

    public String getConfirmedSender() {
        return confirmedSender;
    }

    public void setConfirmedSender(String confirmedSender) {
        this.confirmedSender = confirmedSender;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}