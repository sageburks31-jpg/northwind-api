package com.pluralsight.northwindapi.service;

import com.pluralsight.northwindapi.model.Product;
import com.pluralsight.northwindapi.repository.ProductRepository;

import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        ResponseEntity<Product> responseEntity = ResponseEntity.notFound().build();
        if (product.getProductId() == null) {
            product.setProductId(productRepository.findAll().size() + 1);
        }
        if (productRepository.existsById(product.getProductId())) {
            responseEntity = ResponseEntity.ok(productRepository.findAll().get(productRepository.findAll().size()));
        }
        return responseEntity;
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

    @DeleteMapping("/{id}")
    public void deleteProductById(@PathVariable int id) {
        Optional<Product> product = productRepository.findById(id-1);
        if (product.isPresent()){
            productRepository.delete(productRepository.findAll().get(id));
        }
    }
}
