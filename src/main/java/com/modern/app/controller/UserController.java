package com.modern.app.controller;

import com.modern.app.dto.UserRegistrationRequest;
import com.modern.app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> registerUser(@Valid @RequestBody UserRegistrationRequest registrationRequest) {
        boolean success = userService.registerUser(registrationRequest);

        if (success) {
            return ResponseEntity.ok(Collections.singletonMap("successMessage", "Account successfully created. Please login."));
        } else {
            // Return an appropriate error status and message for business logic failure
            return ResponseEntity.status(HttpStatus.CONFLICT) // 409 Conflict for existing resource
                                 .body(Collections.singletonMap("registrationError", "Username is already registered inside legacy DB."));
        }
    }
}

// src/main/java/com/modern/app/dto/UserRegistrationRequest.java
package com.modern.app.dto;

import lombok.Data;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Data
public class UserRegistrationRequest {
    @NotBlank(message = "Username cannot be blank")
    private String username;
    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Invalid email format")
    private String email;
}

// src/main/java/com/modern/app/service/UserService.java
package com.modern.app.service;

import org.springframework.stereotype.Service;
import com.modern.app.dto.UserRegistrationRequest;

@Service
public class UserService {

    public boolean registerUser(UserRegistrationRequest registrationRequest) {
        String username = registrationRequest.getUsername();
        String email = registrationRequest.getEmail();

        System.out.println("Processing registration for: " + username + " with email: " + email);

        // Simulation of database save, retaining original business logic
        if (username.contains("error")) {
            // Simulate an existing user or other error condition based on legacy logic
            return false;
        }

        return true;
    }
}