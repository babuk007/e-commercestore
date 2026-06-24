package com.modern.app.controller;

import com.modern.app.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/list")
    public String listProducts(@RequestParam(value = "searchQuery", required = false) String searchQuery, Model model) {
        List<String> filteredProducts = productService.searchProducts(searchQuery);
        model.addAttribute("products", filteredProducts);
        return "list"; // This resolves to a view named 'list' (e.g., list.html with Thymeleaf)
    }
}

// --- Additionally, you would create the following files: ---

// File: src/main/java/com/modern/app/service/ProductService.java
/*
package com.modern.app.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final List<String> ALL_PRODUCTS = List.of(
        "Legacy Enterprise Server Java EE Edition",
        "Advanced Struts Modernizer Book",
        "EJB 2.1 deployment descriptors manual",
        "Modern Spring Boot 3.x Cookbook"
    );

    public List<String> searchProducts(String searchQuery) {
        if (searchQuery == null || searchQuery.trim().isEmpty()) {
            return new ArrayList<>(ALL_PRODUCTS); // Return a mutable copy
        }

        String lowerCaseQuery = searchQuery.toLowerCase();
        return ALL_PRODUCTS.stream()
                .filter(p -> p.toLowerCase().contains(lowerCaseQuery))
                .collect(Collectors.toList());
    }
}
*/