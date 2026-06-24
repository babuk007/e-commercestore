package com.modern.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ProductController {

    @GetMapping("/products")
    public String listProducts(@RequestParam(value = "searchQuery", required = false) String searchQuery, Model model) {
        // Mock list of database products (business logic retained)
        List<String> products = new ArrayList<>();
        products.add("Legacy Enterprise Server Java EE Edition");
        products.add("Advanced Struts Modernizer Book");
        products.add("EJB 2.1 deployment descriptors manual");
        products.add("Modern Spring Boot 3.x Cookbook");

        List<String> filteredProducts = new ArrayList<>();
        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            for (String p : products) {
                if (p.toLowerCase().contains(searchQuery.toLowerCase())) {
                    filteredProducts.add(p);
                }
            }
        } else {
            filteredProducts = products;
        }

        // Instead of request.setAttribute, use Spring's Model object
        model.addAttribute("products", filteredProducts);

        // Return the logical view name (e.g., resolves to src/main/resources/templates/list.html)
        return "list";
    }
}