package com.microservice.service;

import com.microservice.pojo.Product;
import com.microservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    ProductRepository productRepository;

    public Product saveProduct(Product product){
        return productRepository.save(product);
    }

    public Product getProductById(String productId){
        Optional<Product> productOptional = productRepository.findById(productId);
        if(productOptional.isEmpty())
            throw new RuntimeException("Product Not found");
        return productOptional.get();
    }

    public Product updateProductStock(String productId,Long stock){
            Product product = getProductById(productId);
            product.setStock(product.getStock()- stock);
            return productRepository.save(product);
    }
}
