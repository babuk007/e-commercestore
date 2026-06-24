package com.modern.app.controller;

import com.modern.app.dto.FeedbackRequestDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class FeedbackController {

    @PostMapping("/feedback")
    public String handleFeedbackSubmission(@ModelAttribute FeedbackRequestDto feedbackRequestDto, Model model) {

        String senderName = feedbackRequestDto.getSenderName();
        String comments = feedbackRequestDto.getComments();
        int rating = feedbackRequestDto.getRating();

        System.out.println("New customer feedback received from: " + senderName);
        System.out.println("Rating: " + rating + " / 5. Comments: " + comments);

        // Simulation of storing review (business logic retained)
        model.addAttribute("confirmedSender", senderName);
        model.addAttribute("feedbackReceived", "Thank you for rating our modern Spring Boot application.");

        // This will resolve to a view named "feedback-success" (e.g., feedback-success.html in Thymeleaf)
        return "feedback-success";
    }
}

// src/main/java/com/modern/app/dto/FeedbackRequestDto.java
package com.modern.app.dto;

public class FeedbackRequestDto {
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
