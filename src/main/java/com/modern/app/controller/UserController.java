package com.modern.app.controller;

import com.modern.app.dto.UserRegistrationRequest;
import com.modern.app.service.UserService;
import com.modern.app.exception.UserRegistrationException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.validation.Valid;

import java.util.HashMap;
import java.util.Map;

/**
 * REST controller for handling user-related operations, replacing the legacy Struts UserAction.
 * Provides an API endpoint for user registration.
 */
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor // Automatically generates a constructor with final fields, enabling dependency injection
public class UserController {

    private final UserService userService;

    /**
     * Handles the registration of a new user.
     * Replaces the execute method of the legacy Struts UserAction.
     * @param request The UserRegistrationRequest DTO containing user registration details.
     * @return A ResponseEntity indicating the success or failure of the registration.
     */
    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> registerUser(@Valid @RequestBody UserRegistrationRequest request) {
        Map<String, String> response = new HashMap<>();
        try {
            String message = userService.registerUser(request);
            response.put("successMessage", message);
            // Return 201 Created for successful resource creation
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (UserRegistrationException e) {
            response.put("registrationError", e.getMessage());
            // Return 400 Bad Request for business logic errors like duplicate username
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }
}
