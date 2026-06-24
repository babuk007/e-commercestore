package com.modern.app.controller;

import com.modern.app.dto.UserRegistrationRequest;
import com.modern.app.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> registerUser(@RequestBody UserRegistrationRequest request) {

        String username = request.getUsername();
        String email = request.getEmail();

        System.out.println("Processing registration for: " + username + " with email: " + email);

        // Simulation of database save
        if (username.contains("error")) {
            // Return a BAD_REQUEST status with an error message
            return new ResponseEntity<>(new ApiResponse(false, "Username is already registered inside legacy DB."), HttpStatus.BAD_REQUEST);
        }

        // Return an OK status with a success message
        return new ResponseEntity<>(new ApiResponse(true, "Account successfully created. Please login."), HttpStatus.OK);
    }
}