package com.modern.app.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {

    // In a real application, this would typically come from a @Service or repository layer.
    private final List<String> ALL_PRODUCTS = List.of(
        "Legacy Enterprise Server Java EE Edition",
        "Advanced Struts Modernizer Book",
        "EJB 2.1 deployment descriptors manual",
        "Modern Spring Boot 3.x Cookbook"
    );

    @GetMapping("/products")
    public String listProducts(
            @RequestParam(value = "searchQuery", required = false) String searchQuery,
            Model model) {
        
        List<String> filteredProducts;

        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            String lowerCaseQuery = searchQuery.toLowerCase();
            filteredProducts = ALL_PRODUCTS.stream()
                .filter(p -> p.toLowerCase().contains(lowerCaseQuery))
                .collect(Collectors.toList());
        } else {
            filteredProducts = new ArrayList<>(ALL_PRODUCTS); // Return a mutable copy if needed elsewhere
        }

        model.addAttribute("products", filteredProducts);
        return "list"; // This resolves to src/main/resources/templates/list.html (e.g., with Thymeleaf)
    }
}