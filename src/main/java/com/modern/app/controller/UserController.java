package com.modern.app.controller; 
 
import com.modern.app.dto.RegistrationResponse; 
import com.modern.app.dto.UserRegistrationRequest; 
import com.modern.app.exception.RegistrationException; 
import com.modern.app.service.UserService; 
import lombok.RequiredArgsConstructor; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RestController; 
 
/**
 * Modernized Spring Boot REST Controller for user registration.
 * Replaces the legacy Struts UserAction.
 */
@RestController
@RequestMapping("/api/users") // Defines the base path for user-related API endpoints
@RequiredArgsConstructor // Automatically generates a constructor with final fields for dependency injection
public class UserController {
 
    private final UserService userService; // Injects the UserService using constructor injection
 
    /**
     * Handles user registration requests.
     * Replaces the execute method of the Struts Action.
     * @param request The UserRegistrationRequest DTO, populated from the JSON request body.
     * @return A ResponseEntity containing a RegistrationResponse DTO with status and message.
     */
    @PostMapping("/register") // Maps POST requests to /api/users/register
    public ResponseEntity<RegistrationResponse> registerUser(@RequestBody UserRegistrationRequest request) {
        try {
            userService.registerUser(request); // Delegate business logic to the service layer
            // If successful, return 200 OK with a success message
            return ResponseEntity.ok(new RegistrationResponse("success", "Account successfully created. Please login."));
        } catch (RegistrationException e) {
            // If a RegistrationException occurs, return 400 Bad Request with the error message
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                                 .body(new RegistrationResponse("failure", e.getMessage()));
        }
    }
}

// --- Supporting DTOs, Service, and Exception classes (would be in separate files) ---

// src/main/java/com/modern/app/dto/UserRegistrationRequest.java
package com.modern.app.dto;

import lombok.Data;

/**
 * DTO for incoming user registration requests. Replaces Struts UserForm.
 */
@Data // Lombok annotation to generate getters, setters, toString, equals, and hashCode
public class UserRegistrationRequest {
    private String username;
    private String email;
}

// src/main/java/com/modern/app/dto/RegistrationResponse.java
package com.modern.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO for outgoing registration responses.
 */
@Data
@AllArgsConstructor // Lombok annotation to generate a constructor with all fields
public class RegistrationResponse {
    private String status; // e.g., "success" or "failure"
    private String message; // Explanatory message
}

// src/main/java/com/modern/app/exception/RegistrationException.java
package com.modern.app.exception;

/**
 * Custom exception for user registration errors.
 */
public class RegistrationException extends RuntimeException {
    public RegistrationException(String message) {
        super(message);
    }
}

// src/main/java/com/modern/app/service/UserService.java
package com.modern.app.service;

import com.modern.app.dto.UserRegistrationRequest;
import com.modern.app.exception.RegistrationException;
import org.springframework.stereotype.Service;

/**
 * Service layer for handling user-related business logic.
 * Replaces business logic previously embedded in Struts Action.
 */
@Service // Marks this class as a Spring service component
public class UserService {

    public void registerUser(UserRegistrationRequest request) {
        System.out.println("Processing registration for: " + request.getUsername() + " with email: " + request.getEmail());

        // Simulation of database save logic from legacy code
        if (request.getUsername().contains("error")) {
            throw new RegistrationException("Username is already registered inside legacy DB.");
        }
        // In a real application, this would involve calling a repository to persist user data.
    }
}