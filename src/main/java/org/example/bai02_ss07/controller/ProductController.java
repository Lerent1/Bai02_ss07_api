package org.example.bai02_ss07.controller;

import lombok.RequiredArgsConstructor;
import org.example.bai02_ss07.service.ProductService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping("/add")
    public String addProduct(@RequestParam String name) {
        productService.addProduct(name);
        return "Them thanh cong";
    }
}