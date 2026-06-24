package com.modern.app.controller;

import com.modern.app.dto.FeedbackRequest;
import com.modern.app.dto.FeedbackResponse;
import com.modern.app.service.FeedbackService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// FeedbackController.java
@RestController
@RequestMapping("/api/feedback")
@RequiredArgsConstructor
@Slf4j
public class FeedbackController {

    private final FeedbackService feedbackService;

    @PostMapping
    public ResponseEntity<FeedbackResponse> submitFeedback(@RequestBody FeedbackRequest request) {
        log.info("Received new customer feedback request from: {}", request.getSenderName());

        FeedbackResponse response = feedbackService.processFeedback(request);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

// FeedbackRequest.java
package com.modern.app.dto;

import lombok.Data;

@Data
public class FeedbackRequest {
    private String senderName;
    private String comments;
    private int rating;
}

// FeedbackResponse.java
package com.modern.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackResponse {
    private String confirmedSender;
    private String message;
}

// FeedbackService.java
package com.modern.app.service;

import com.modern.app.dto.FeedbackRequest;
import com.modern.app.dto.FeedbackResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class FeedbackService {

    public FeedbackResponse processFeedback(FeedbackRequest request) {
        // Original business logic retained
        String senderName = request.getSenderName();
        String comments = request.getComments();
        int rating = request.getRating();

        log.info("Processing feedback - Sender: {}, Rating: {}/5, Comments: {}", senderName, rating, comments);

        // Simulation of storing review (e.g., saving to a database)
        // In a real application, this would involve calling a repository layer

        String confirmationMessage = "Thank you for rating our storefront. Your feedback is valuable!";

        return new FeedbackResponse(senderName, confirmationMessage);
    }
}
