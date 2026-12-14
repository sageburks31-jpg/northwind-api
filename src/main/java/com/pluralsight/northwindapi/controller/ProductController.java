package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.model.*;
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
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        Optional<Product> product = productRepository.findById(id-1);
        if (product.isPresent()){
            return ResponseEntity.ok(product.get());
        }
        return ResponseEntity.notFound().build();
    }

//    @PostMapping
//    public Product addProduct(@RequestBody Product product) {
//        boolean isPresent = false;
//        for (Product product1 : productList) {
//            if (Objects.equals(product.getProductId(), product1.getProductId())){
//                isPresent = true;
//                break;
//            }
//        }
//        if (!isPresent) {
//            product.setProductId(productList.size());
//            productList.add(product);
//        }
//        return getProductById(productList.size());
//    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateProduct(@PathVariable int id, @RequestBody Product changes) {
        ResponseEntity<Object> responseEntity = ResponseEntity.notFound().build();
        Optional<Product> product = productRepository.findById(id-1);
        if (product.isPresent()){
            responseEntity = ResponseEntity.ok(product.get());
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

    public ProductRepository getProductRepository() {
        return productRepository;
    }
}
