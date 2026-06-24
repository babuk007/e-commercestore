package com.modern.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class ProductController {

    @GetMapping("/products")
    public String listProducts(
            @RequestParam(value = "searchQuery", required = false) String searchQuery,
            Model model) {
        
        // Mock list of database products (formerly in the Action)
        List<String> products = new ArrayList<>();
        products.add("Legacy Enterprise Server Java EE Edition");
        products.add("Advanced Struts Modernizer Book");
        products.add("EJB 2.1 deployment descriptors manual");
        products.add("Modern Spring Boot 3.x Cookbook");
        
        List<String> filteredProducts;
        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            String lowerCaseQuery = searchQuery.toLowerCase();
            filteredProducts = products.stream()
                                     .filter(p -> p.toLowerCase().contains(lowerCaseQuery))
                                     .collect(Collectors.toList());
        } else {
            filteredProducts = products;
        }

        // Instead of request.setAttribute, use Spring's Model
        model.addAttribute("products", filteredProducts);
        
        // Return the logical view name (e.g., productList.html or productList.jsp)
        return "productList"; 
    }
}