package com.modern.app.controller;

import com.modern.app.dto.FeedbackRequest;
import com.modern.app.dto.FeedbackResponse;
import com.modern.app.service.FeedbackService;
import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@RestController
@RequestMapping("/api/feedback")
@RequiredArgsConstructor
public class FeedbackController {

    private final FeedbackService feedbackService;

    @PostMapping
    public ResponseEntity<FeedbackResponse> submitFeedback(@Valid @RequestBody FeedbackRequest feedbackRequest) {
        FeedbackResponse response = feedbackService.processFeedback(feedbackRequest);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

// --- Supporting DTOs and Service classes (typically in separate files) ---

// src/main/java/com/modern/app/dto/FeedbackRequest.java
@Data
class FeedbackRequest {
    @NotBlank(message = "Sender name is required")
    private String senderName;
    @NotBlank(message = "Comments are required")
    private String comments;
    @Min(value = 1, message = "Rating must be at least 1")
    @Max(value = 5, message = "Rating must be at most 5")
    private int rating;
}

// src/main/java/com/modern/app/dto/FeedbackResponse.java
@Data
@Builder
class FeedbackResponse {
    private String confirmedSender;
    private String message;
}

// src/main/java/com/modern/app/service/FeedbackService.java
@Service
class FeedbackService {

    private static final Logger log = LoggerFactory.getLogger(FeedbackService.class);

    public FeedbackResponse processFeedback(FeedbackRequest feedbackRequest) {
        log.info("New customer feedback received from: {}", feedbackRequest.getSenderName());
        log.info("Rating: {} / 5. Comments: {}", feedbackRequest.getRating(), feedbackRequest.getComments());

        // Simulation of storing review (e.g., saving to a database)
        // In a real application, this would involve a repository interaction

        return FeedbackResponse.builder()
                .confirmedSender(feedbackRequest.getSenderName())
                .message("Thank you for rating our Spring Boot storefront.")
                .build();
    }
}