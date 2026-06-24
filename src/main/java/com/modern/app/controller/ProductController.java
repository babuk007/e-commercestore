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

    @GetMapping
    public String listProducts(
            @RequestParam(value = "searchQuery", required = false) String searchQuery,
            Model model) {

        List<String> filteredProducts = productService.searchProducts(searchQuery);
        model.addAttribute("products", filteredProducts);
        return "products-list"; // This assumes a Thymeleaf template named products-list.html
    }
}
