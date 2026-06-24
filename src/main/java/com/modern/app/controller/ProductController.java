package com.modern.app.controller;

import com.modern.app.dto.ProductSearchForm;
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

    @GetMapping
    public String listProducts(@RequestParam(value = "searchQuery", required = false) String searchQuery,
                               Model model) {
        
        List<String> filteredProducts = productService.searchProducts(searchQuery);
        
        model.addAttribute("products", filteredProducts);
        model.addAttribute("productSearchForm", new ProductSearchForm(searchQuery)); // For form pre-population if needed
        
        return "products"; // This will resolve to src/main/resources/templates/products.html
    }
}

// --- Additional files created for modernization ---

// src/main/java/com/modern/app/dto/ProductSearchForm.java
/*
package com.modern.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductSearchForm {
    private String searchQuery;
}
*/

// src/main/java/com/modern/app/service/ProductService.java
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

    public List<String> searchProducts(String query) {
        if (query == null || query.trim().isEmpty()) {
            return new ArrayList<>(ALL_PRODUCTS);
        } else {
            String lowerCaseQuery = query.toLowerCase();
            return ALL_PRODUCTS.stream()
                    .filter(p -> p.toLowerCase().contains(lowerCaseQuery))
                    .collect(Collectors.toList());
        }
    }
}
*/

// src/main/resources/templates/products.html (Example Thymeleaf template)
/*
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <title>Product List</title>
</head>
<body>
    <h1>Products</h1>
    <form th:action="@{/products}" method="get" th:object="${productSearchForm}">
        <input type="text" th:field="*{searchQuery}" placeholder="Search products..."/>
        <button type="submit">Search</button>
    </form>
    <div th:if="${#lists.isEmpty(products)}">
        <p>No products found.</p>
    </div>
    <ul th:if="${!#lists.isEmpty(products)}">
        <li th:each="product : ${products}" th:text="${product}">Product Name</li>
    </ul>
</body>
</html>
*/