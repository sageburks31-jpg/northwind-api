package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.model.Product;
import com.pluralsight.northwindapi.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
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

//    @DeleteMapping("/{id}")
//    public void deleteProduct(@PathVariable int id) {
//        for (Product product : productRepository) {
//            if (product.getProductId() == id -1) {
//                productRepository.remove(id -1);
//                break;
//            }
//        }
//    }
}
