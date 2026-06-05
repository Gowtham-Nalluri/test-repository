package com.microservice.controller;

import com.microservice.pojo.Product;
import com.microservice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProductController {

    @Autowired
    ProductService productService;

    @PostMapping("/products")
    public Product saveProduct(@RequestBody Product product){
        return productService.saveProduct(product);
    }

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable String id) {
        return productService.getProductById(id);
    }

    @PutMapping("/products/{id}")
    public Product updateProductStock(@PathVariable String id,@RequestParam Long stock) {
        return productService.updateProductStock(id,stock);
    }
}
