package com.practicaltest.getpost.controllers;

import org.springframework.web.bind.annotation.*;

import com.practicaltest.getpost.models.dto.requests.CreateProductRequest;
// import com.practicaltest.getpost.models.dto.responses.ProductResponse;
import com.practicaltest.getpost.services.ProductService;


@RestController
@RequestMapping("api/product")
public class ProductController {
    
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // @PostMapping
    // public ProductResponse createProduct(@RequestBody CreateProductRequest request) {
    //     return productService.createProduct(request);
    // }

    @PostMapping
    public String createProduct(@RequestBody CreateProductRequest request) {
        return productService.createProduct(request);
    }

}
