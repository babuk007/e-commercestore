package com.modern.app.controller;

import com.modern.app.dto.LoginRequest;
import com.modern.app.service.LoginService;
import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;

    // Handles displaying the login form
    // Corresponds to input="/pages/login.jsp" from struts-config for initial access
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        if (!model.containsAttribute("loginRequest")) {
            model.addAttribute("loginRequest", new LoginRequest());
        }
        return "login"; // Maps to src/main/resources/templates/login.html
    }

    // Handles login form submission
    // Corresponds to <action path="/login" ... validate="true">
    @PostMapping("/login")
    public String processLogin(@Valid @ModelAttribute("loginRequest") LoginRequest loginRequest,
                               BindingResult bindingResult,
                               RedirectAttributes redirectAttributes,
                               Model model) {
        if (bindingResult.hasErrors()) {
            // Corresponds to <forward name="failure" path="/pages/login.jsp"/>
            // Re-display the form with errors
            model.addAttribute("loginRequest", loginRequest); // Add the invalid request back to model
            return "login";
        }

        if (loginService.authenticate(loginRequest)) {
            // Corresponds to <forward name="success" path="/pages/products.jsp"/>
            // In a real application, typically set session/security context here
            redirectAttributes.addFlashAttribute("message", "Login successful!");
            return "redirect:/products"; // Redirect to a products controller
        } else {
            // Corresponds to <forward name="failure" path="/pages/login.jsp"/>
            bindingResult.reject("login.invalid", "Invalid username or password.");
            model.addAttribute("loginRequest", loginRequest); // Add the invalid request back to model
            return "login";
        }
    }
}