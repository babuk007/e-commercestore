package com.modern.app.controller;

import com.modern.app.dto.FeedbackRequest;
import com.modern.app.service.FeedbackService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/feedback")
@RequiredArgsConstructor
public class FeedbackController {

    private static final Logger logger = LoggerFactory.getLogger(FeedbackController.class);
    private final FeedbackService feedbackService;

    @PostMapping
    public ResponseEntity<String> submitFeedback(@RequestBody FeedbackRequest feedbackRequest) {
        logger.info("Received feedback request: {}", feedbackRequest);
        feedbackService.processFeedback(feedbackRequest);
        return new ResponseEntity<>("Thank you for your feedback!", HttpStatus.OK);
    }
}

// --- src/main/java/com/modern/app/dto/FeedbackRequest.java ---
package com.modern.app.dto;

import lombok.Data;

@Data
public class FeedbackRequest {
    private String senderName;
    private String comments;
    private int rating;
}

// --- src/main/java/com/modern/app/service/FeedbackService.java ---
package com.modern.app.service;

import com.modern.app.dto.FeedbackRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class FeedbackService {

    private static final Logger logger = LoggerFactory.getLogger(FeedbackService.class);

    public void processFeedback(FeedbackRequest feedbackRequest) {
        String senderName = feedbackRequest.getSenderName();
        String comments = feedbackRequest.getComments();
        int rating = feedbackRequest.getRating();

        logger.info("New customer feedback received from: {}", senderName);
        logger.info("Rating: {} / 5. Comments: {}", rating, comments);

        // In a real application, this would involve:
        // 1. Calling a repository to save feedback to a database
        // 2. Potentially publishing an event for other services
        // 3. Sending notifications, etc.

        // For now, we simulate success
        logger.info("Feedback from {} successfully processed.", senderName);
    }
}
