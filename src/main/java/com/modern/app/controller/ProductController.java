package com.modern.app.controller;

import com.modern.app.dto.ProductSearchRequest;
import com.modern.app.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;

/**
 * Modernized controller replacing the legacy Struts ProductAction.
 * Handles requests related to product listing and searching.
 */
@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    /**
     * Handles GET requests to display a list of products, with optional filtering.
     * Corresponds to the logic previously in ProductAction.execute.
     *
     * @param searchRequest Data Transfer Object containing the search query.
     * @param model Spring Model to pass data to the view.
     * @return The logical view name 'products-list'.
     */
    @GetMapping("/list")
    public String listProducts(@ModelAttribute ProductSearchRequest searchRequest, Model model) {
        String query = searchRequest.getSearchQuery();
        List<String> filteredProducts = productService.searchProducts(query);
        model.addAttribute("products", filteredProducts);
        return "products-list"; // Assumes a Thymeleaf or JSP template named products-list.html/jsp exists in src/main/resources/templates
    }
}

// --- Supporting DTO (ProductSearchRequest.java) ---
// package com.modern.app.dto;
// import lombok.Data;
// public class ProductSearchRequest {
//     private String searchQuery;
// }

// --- Supporting Service (ProductService.java) ---
// package com.modern.app.service;
// import org.springframework.stereotype.Service;
// import java.util.List;
// import java.util.stream.Collectors;
//
// @Service
// public class ProductService {
//
//    private final List<String> ALL_PRODUCTS = List.of(
//        "Legacy Enterprise Server Java EE Edition",
//        "Advanced Struts Modernizer Book",
//        "EJB 2.1 deployment descriptors manual",
//        "Modern Spring Boot 3.x Cookbook"
//    );
//
//    public List<String> searchProducts(String query) {
//        if (query == null || query.trim().isEmpty()) {
//            return ALL_PRODUCTS;
//        }
//        String lowerCaseQuery = query.toLowerCase();
//        return ALL_PRODUCTS.stream()
//                .filter(p -> p.toLowerCase().contains(lowerCaseQuery))
//                .collect(Collectors.toList());
//    }
// }
