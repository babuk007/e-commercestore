package com.modern.app.controller;

import com.modern.app.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/products")
    public String listProducts(@RequestParam(value = "searchQuery", required = false) String searchQuery, Model model) {
        List<String> products = productService.searchProducts(searchQuery);
        model.addAttribute("products", products);
        return "products"; // This would typically resolve to a template like src/main/resources/templates/products.html
    }
}