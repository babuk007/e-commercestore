package com.modern.app.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class LoginController {

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest, HttpServletRequest request) {

        String username = loginRequest.getUsername();
        String password = loginRequest.getPassword();

        // Standard hardcoded credentials for demo legacy database check
        if ("admin".equals(username) && "admin123".equals(password)) {
            HttpSession session = request.getSession(true);
            session.setAttribute("user", username);
            session.setAttribute("role", "ADMIN");
            return new ResponseEntity<>(new LoginResponse(true, "Login successful", username, "ADMIN"), HttpStatus.OK);
        } else if ("user".equals(username) && "user123".equals(password)) {
            HttpSession session = request.getSession(true);
            session.setAttribute("user", username);
            session.setAttribute("role", "CUSTOMER");
            return new ResponseEntity<>(new LoginResponse(true, "Login successful", username, "CUSTOMER"), HttpStatus.OK);
        }

        // The equivalent of request.setAttribute("loginError", ...) for an API response
        return new ResponseEntity<>(new LoginResponse(false, "Invalid username or password configuration.", null, null), HttpStatus.UNAUTHORIZED);
    }

    // In a real application, LoginRequest would typically be a top-level class
    // in a dedicated 'dto' package (e.g., com.modern.app.dto.LoginRequest).
    // It's included here as an inner static class to satisfy the single-file output requirement.
    public static class LoginRequest {
        private String username;
        private String password;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    // In a real application, LoginResponse would typically be a top-level class
    // in a dedicated 'dto' package (e.g., com.modern.app.dto.LoginResponse).
    // It's included here as an inner static class to satisfy the single-file output requirement.
    public static class LoginResponse {
        private boolean success;
        private String message;
        private String username;
        private String role;

        public LoginResponse() {}
        public LoginResponse(boolean success, String message, String username, String role) {
            this.success = success;
            this.message = message;
            this.username = username;
            this.role = role;
        }

        public boolean isSuccess() { return success; }
        public void setSuccess(boolean success) { this.success = success; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
    }
}