package com.pluralsight.northwindapi.service;

import com.pluralsight.northwindapi.model.Product;
import com.pluralsight.northwindapi.repository.ProductRepository;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Integer id) {
        var product = productRepository.findById(id);
        return product.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Product addProduct(Product product) {
        product.setProductId(productRepository.findAll().size() + 1);
        return productRepository.save(product);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateProduct(@PathVariable int id, @RequestBody Product changes) {
        ResponseEntity<Object> responseEntity = ResponseEntity.notFound().build();
        Optional<Product> product = productRepository.findById(id-1);
        if (product.isPresent()){
            product = Optional.ofNullable(changes);
            responseEntity = ResponseEntity.ok(product);
        }
        return responseEntity;
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteProduct(@PathVariable int id) {
        ResponseEntity<Void> responseEntity = ResponseEntity.notFound().build();
        if (productExists(id)) {
            productExists(id);
            responseEntity = ResponseEntity.noContent().build();
        }
        return responseEntity;
    }

    public boolean productExists(int id){
        return productRepository.existsById(id);
    }
}
