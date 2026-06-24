package com.modern.app.controller;

import com.modern.app.dto.LoginRequest;
import com.modern.app.service.LoginService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/login")
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;

    @GetMapping
    public String showLoginForm(Model model) {
        model.addAttribute("loginRequest", new LoginRequest());
        return "login"; // Assumes a 'login.html' Thymeleaf template exists
    }

    @PostMapping
    public String processLogin(@ModelAttribute LoginRequest loginRequest,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {

        LoginService.LoginResult result = loginService.authenticate(loginRequest.getUsername(), loginRequest.getPassword());

        if (result.isAuthenticated()) {
            session.setAttribute("user", result.getUsername());
            session.setAttribute("role", result.getRole());
            return "redirect:/dashboard"; // Redirect to a success page/controller
        } else {
            redirectAttributes.addFlashAttribute("loginError", "Invalid username or password configuration.");
            return "redirect:/login"; // Redirect back to login page with error
        }
    }
}
